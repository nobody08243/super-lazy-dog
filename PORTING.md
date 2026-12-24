# 移植指南（换 MC 版本时看这个）

本模组按「版本敏感的代码集中、其余代码与版本无关」的方式分层。
换 MC 版本时只需要动下面列出的几处，其余文件（`SldSettings`、`SldExtension`、`SuperLazyDogMod`、`GhostRestore` 的逻辑、lang、`fabric.mod.json` 的结构）都不用改。

## 分层

| 层 | 文件 | 作用 | 换版本要改？ |
| --- | --- | --- | --- |
| 入口 | `SuperLazyDogMod` / `SldExtension` | 注册 Carpet 扩展；用**自己的 SettingsManager**（identifier = `super-lazy-dog` → Carpet 生成 `/super-lazy-dog`，再在 `registerCommands` 里把整棵命令树挂到 `/carpet` 下得到 `/carpet super-lazy-dog ...`；配置 `world/super-lazy-dog.conf`）；提供 lang | 只在 Carpet API 大改时 |
| 规则 | `SldSettings` | 9 个 `@Rule` 布尔开关，默认全 `false` | 不用 |
| 兼容层 | `compat/SldBlockCompat` | **唯一**直接点名方块（`Blocks.BUDDING_AMETHYST` 等 5 个 + `OBSIDIAN`/`CRYING_OBSIDIAN`/`ANCIENT_DEBRIS`）和 `BlockStateProperties.WATERLOGGED` 的文件 | 方块注册名变了才改 |
| 逻辑 | `ghost/GhostRestore` | 活塞穿过幽灵方块后的放回逻辑；用到 `BlockEntity.saveWithFullMetadata(RegistryAccess)` / `BlockEntity.loadStatic(pos, state, tag, RegistryAccess)` / `Level.registryAccess()` / `Level.setBlockEntity` / `Block.UPDATE_CLIENTS`/`UPDATE_KNOWN_SHAPE` | 只在 BlockEntity 序列化 API 变了才改 |
| Mixin | `mixins/*` | 全部版本敏感的注入点 | **主要改这里** |

## Mixin 注入点清单（当前 = MC 1.21.11 / Mojang 映射）

| Mixin | 目标类 | 目标方法（1.21.11） | 干什么 |
| --- | --- | --- | --- |
| `BlockMixin` | `Block` | `getExplosionResistance()` | 幽灵方块 → 1200；黑曜石 / 哭泣的黑曜石 → 1（`obsidianBlastResistanceOne`）；下界残骸 → 1（`ancientDebrisBlastResistanceOne`） |
| `BlockStateBaseMixin` | `BlockBehaviour.BlockStateBase` | `getDestroySpeed(BlockGetter, BlockPos)` | 幽灵方块 → -1（挖不动） |
| 同上 | 同上 | `getCollisionShape(BlockGetter, BlockPos, CollisionContext)` | 非玩家实体 → 空碰撞箱 |
| 同上 | 同上 | `getPistonPushReaction()` | 幽灵方块 → `PushReaction.DESTROY` |
| 同上 | 同上 | `isRedstoneConductor(BlockGetter, BlockPos)` | 幽灵方块 → false |
| `ExplosionDamageCalculatorMixin` | `ExplosionDamageCalculator` | `getBlockExplosionResistance(Explosion, BlockGetter, BlockPos, BlockState, FluidState)` | 含水方块忽略内部水的抗性 |
| `LiquidBlockMixin` | `LiquidBlock` | `shouldSpreadLiquid(Level, BlockPos, BlockState)`（private，HEAD） | 只有「流动岩浆 + 水平方向有水」跳过圆石（先看上方的水：有就走原版变圆石；源头岩浆 → 黑曜石、灵魂土 + 蓝冰 → 玄武岩仍走原版），流动岩浆继续照常 tick、流动 |
| `LavaFluidMixin` | `LavaFluid` | `canBeReplacedWith(FluidState, BlockGetter, BlockPos, Fluid, Direction)`（HEAD 返回 false，仅 `fluid` 是水时） | 跳过凝固后，水不会再从上往下把流动岩浆格替换成水 |
| `FlowingFluidMixin` | `FlowingFluid` | `canPassThrough(BlockGetter, Fluid, BlockPos, BlockState, Direction, BlockPos, BlockState, FluidState)`（private，HEAD 返回 false） | 横向流动时，装着另一种流体的 `LiquidBlock` 格子视为不可流入：水不会从侧面冲掉岩浆、岩浆也不会从侧面冲掉水 |
| `PistonBaseBlockMixin` | `PistonBaseBlock` | `moveBlocks(Level, BlockPos, Direction, boolean)`（`@WrapMethod`，MixinExtras） | 打开 `GhostRestore` 的记录开关 |
| 同上 | 同上 | `isPushable(BlockState, Level, BlockPos, Direction, boolean, Direction)`（static） | 幽灵方块按 `allowDestroy` 放行 |
| 同上 | 同上 | `triggerEvent(...)` 里对 `Level.removeBlock(BlockPos, boolean)` 的调用（`@Redirect`） | 收回活塞时别把幽灵方块删掉 |
| `LevelMixin` | `Level` | `setBlock(BlockPos, BlockState, int, int)`（HEAD/RETURN） | 记录活塞移走的幽灵方块 |
| `BaseRailBlockMixin` | `BaseRailBlock` | `canSurvive(BlockState, LevelReader, BlockPos)`（HEAD）和 `shouldBeRemoved(BlockPos, Level, RailShape)`（private static，HEAD） | `endPortalFrameGhost` 打开时，幽灵末地传送门框架按满格撑住铁轨：放置时（canSurvive）和旁边方块变化时（shouldBeRemoved）都不掉；框架被活塞顶掉等放回期间（`GhostRestore.isPending`）也不掉。注意原版铁轨的掉落判定在 `shouldBeRemoved` 里直接调 `canSupportRigidBlock`，只钩 `canSurvive` 不够 |
| 同上 | 同上 | `tickBlockEntities()`（TAIL） | 倒计时放回 |

> 1.21.11 的爆炸射线抗性入口在 `ExplosionDamageCalculator.getBlockExplosionResistance`（`ServerExplosion.calculateExplodedPositions` 调它，`EntityBasedExplosionDamageCalculator` / `SimpleExplosionDamageCalculator` 也会 `super` 到这里），所以 TNT、TNT 矿车、苦力怕、风弹等都走这一条。

> 岩浆/水规则的三处钩子及分工：`LiquidBlock.shouldSpreadLiquid` 里只跳过「流动岩浆 + 水平方向有水」的圆石（HEAD 判断：非源头、且正上方没有水、四个水平方向有水才返回 true，所以「水在流动岩浆上方 → 圆石」保持原版；源头岩浆 → 黑曜石、灵魂土 + 蓝冰 → 玄武岩、`LavaFluid.spreadTo` 的「岩浆往下流到水上方 → 水变石头」全部保持原版，所以没有动 `spreadTo`）；跳过凝固后原版靠凝固挡住的两件事要补：水从侧面流进岩浆格（`FlowingFluid.canPassThrough`）和水从上往下流进岩浆格（`LavaFluid.canBeReplacedWith`）。注意别去钩 `FlowingFluid.canHoldSpecificFluid`：那条「岩浆 → 水变石头」的路径会以 `fluid = Fluids.EMPTY` 调它，按 `fluid` 比较会把石头也一起挡掉。

## 移植步骤

1. `gradle.properties` 改：
   - `minecraft_version`（目标 MC）
   - `carpet_version`，并把 `libs/fabric-carpet-<mc版本>-<版本>.jar` 换成对应版本（[Carpet 版本列表](https://modrinth.com/mod/carpet/versions)，要挑目标 MC 的版本）
   - `loader_version`、`loom_version` 视需要
2. `fabric.mod.json` 的 `depends.minecraft`（当前 `~1.21.11`）和 `depends.carpet` 改成新版本。
3. 用新版本 MC 的映射跑一次 `gradle build`：编译错误会直接指出改名的类/方法。然后对照上表逐个确认：
   - `javap` 新 MC jar（或先 `gradle build` 让 loom 生成缓存，再用 `.gradle/loom-cache/minecraftMaven/...` 里的 jar）确认上表每个方法名/描述符还在；改名的更新 `@Inject(method = "...")` / `@At(target = "...")`。
   - 特别容易变的两处：`getBlockExplosionResistance`（1.21.11 才搬到 `ExplosionDamageCalculator` 上）和 `isPushable` 的参数列表。
4. 如果 `Blocks.VAULT` 在新版本拆成了两个方块（普通 / 不祥），在 `SldBlockCompat.isGhostBlock` 里给新方块也返回 `SldSettings.vaultGhost`。
5. 构建后用 `javap -v` 看产物里注解值已经变成 `class_xxx` / `method_xxx`（说明 Loom 的 Mixin 重映射生效了），再进游戏验证：
   - `/carpet super-lazy-dog list`（以及别名 `/super-lazy-dog list`）只列本模组 10 条规则；`/carpet list` 里也能看到这 10 条（因为规则同时注册进了 Carpet 主管理器，这才是 Carpet 附属模组的标准形态）
   - 含水方块、黑曜石、5 个幽灵方块各测一次开/关
6. 按需更新 `README.md` 的依赖版本表和本文件里的注入点表。

## 设计约束（改代码时别破坏）

- 规则效果一律**运行期读开关**，不许在初始化时修改 `Block` / `BlockState` 的属性字段或注册表 —— 这是「关掉开关 = 完全原版」的保证。
- 幽灵方块判定只有 `SldBlockCompat.isGhostBlock` 一个入口，5 个开关互不干扰；`anyGhostEnabled()` 只是给热路径做短路。
- `GhostRestore` 只在 `PistonBaseBlock.moveBlocks` 执行期间记录（`beginPistonMove`/`endPistonMove`），不会拦截 `/setblock`、`/fill` 等正常操作。
- 规则同时注册进主管理器（identifier=`carpet`）和自己的管理器（identifier=`super-lazy-dog`），所以同一份规则 lang 要写两套 key：`carpet.rule.<规则名>.*` 和 `super-lazy-dog.rule.<规则名>.*`（`ParsedRule` 按 `<identifier>.rule.<name>.name/.desc/.extra.N` 拼 key），缺任何一套都会在 `parseSettingsClass` 时抛 NPE 启动失败。
- 每条规则的显示名在 lang 里，幽灵类规则的显示名带 `（liuyuexiaoyu1）`，注释里保留参考来源。
