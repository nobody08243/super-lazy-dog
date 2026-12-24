# Super Lazy Dog

![Build](https://github.com/nobody08243/super-lazy-dog/actions/workflows/build.yml/badge.svg)

[English](README.md) | **简体中文**

![cover](docs/cover.png)

Minecraft **1.21.11** · Fabric · **Carpet 附属模组**

作者：**nobody08243 & AI** · 协议：MIT

一个 Carpet 附属小模组，把 10 个互不影响的开关收在一起：让含水方块能被炸掉、让黑曜石和远古残骸能被 TNT 炸掉、让流动岩浆水平碰水不再生成圆石，或者把 6 种「拆不掉」的方块变成幽灵方块。所有规则**默认全关**，效果全部在运行时按开关判断，关掉后和原版一模一样。

> **哪些内容改自别人：** 6 个幽灵方块规则（`buddingAmethystGhost`、`trialSpawnerGhost`、`vaultGhost`、`reinforcedDeepslateGhost`、`endPortalFrameGhost`、`endPortalGhost`）以及「活塞穿过后把方块原样放回」的机制，改自 GitHub 作者 **liuyuexiaoyu1** 的 [Carpet-Igny-Addition](https://github.com/liuyuexiaoyu1/Carpet-Igny-Addition) 里的 `transparentNightmarishBlock` 规则，这几条规则的显示名里也带上了作者名字。其余内容（爆炸规则、岩浆与水规则、命令、翻译）都是本模组原创。完整对照见文末「内容来源 / 致谢」。

## 下载

每个版本的规则基本一样，按你的 Minecraft 版本选对应文件即可（新版本在上）。点文件名直接下载。

1.20.x 没有试炼刷怪笼和宝库方块，所以 1.20.x 的构建只有 8 条规则（`trialSpawnerGhost`、`vaultGhost` 不出现）；1.21+ 是 10 条。

| Minecraft | Fabric Carpet | Java | 下载 | 实机测试 |
| --- | --- | --- | --- | --- |
| **26.4.1** | >=26.4 | 25 | [`super-lazy-dog-1.1.2-mc26.4.1.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc26.4.1/super-lazy-dog-1.1.2-mc26.4.1.jar) | ✅ |
| **26.4** | >=26.4 | 25 | [`super-lazy-dog-1.1.2-mc26.4.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc26.4/super-lazy-dog-1.1.2-mc26.4.jar) | ⚙ |
| **26.3** | >=26.3 | 25 | [`super-lazy-dog-1.1.2-mc26.3.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc26.3/super-lazy-dog-1.1.2-mc26.3.jar) | ⚙ |
| **26.2** | >=26.2 | 25 | [`super-lazy-dog-1.1.2-mc26.2.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc26.2/super-lazy-dog-1.1.2-mc26.2.jar) | ⚙ |
| **26.1.2** | >=26.1 | 25 | [`super-lazy-dog-1.1.2-mc26.1.2.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc26.1.2/super-lazy-dog-1.1.2-mc26.1.2.jar) | ⚙ |
| **26.1.1** | >=26.1 | 25 | [`super-lazy-dog-1.1.2-mc26.1.1.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc26.1.1/super-lazy-dog-1.1.2-mc26.1.1.jar) | ⚙ |
| **26.1** | >=26.1 | 25 | [`super-lazy-dog-1.1.2-mc26.1.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc26.1/super-lazy-dog-1.1.2-mc26.1.jar) | ✅ |
| **1.21.11** | >=1.4.194 | 21 | [`super-lazy-dog-1.1.2-mc1.21.11.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.21.11/super-lazy-dog-1.1.2-mc1.21.11.jar) | ✅ |
| **1.21.10** | >=1.4.188 | 21 | [`super-lazy-dog-1.1.2-mc1.21.10.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.21.10/super-lazy-dog-1.1.2-mc1.21.10.jar) | ⚙ |
| **1.21.9** | >=1.4.185 | 21 | [`super-lazy-dog-1.1.2-mc1.21.9.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.21.9/super-lazy-dog-1.1.2-mc1.21.9.jar) | ⚙ |
| **1.21.8** | >=1.4.177 | 21 | [`super-lazy-dog-1.1.2-mc1.21.8.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.21.8/super-lazy-dog-1.1.2-mc1.21.8.jar) | ✅ |
| **1.21.7** | >=1.4.177 | 21 | [`super-lazy-dog-1.1.2-mc1.21.7.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.21.7/super-lazy-dog-1.1.2-mc1.21.7.jar) | ⚙ |
| **1.21.6** | >=1.4.176 | 21 | [`super-lazy-dog-1.1.2-mc1.21.6.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.21.6/super-lazy-dog-1.1.2-mc1.21.6.jar) | ⚙ |
| **1.21.5** | >=1.4.169 | 21 | [`super-lazy-dog-1.1.2-mc1.21.5.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.21.5/super-lazy-dog-1.1.2-mc1.21.5.jar) | ⚙ |
| **1.21.4** | >=1.4.161 | 21 | [`super-lazy-dog-1.1.2-mc1.21.4.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.21.4/super-lazy-dog-1.1.2-mc1.21.4.jar) | ✅ |
| **1.21.3** | >=1.4.158 | 21 | [`super-lazy-dog-1.1.2-mc1.21.3.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.21.3/super-lazy-dog-1.1.2-mc1.21.3.jar) | ⚙ |
| **1.21.2** | >=1.4.158 | 21 | [`super-lazy-dog-1.1.2-mc1.21.2.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.21.2/super-lazy-dog-1.1.2-mc1.21.2.jar) | ⚙ |
| **1.21.1** | >=1.4.147 | 21 | [`super-lazy-dog-1.1.2-mc1.21.1.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.21.1/super-lazy-dog-1.1.2-mc1.21.1.jar) | ⚙ |
| **1.21** | >=1.4.147 | 21 | [`super-lazy-dog-1.1.2-mc1.21.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.21/super-lazy-dog-1.1.2-mc1.21.jar) | ⚙ |
| **1.20.6** | >=1.4.141 | 21 | [`super-lazy-dog-1.1.2-mc1.20.6.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.20.6/super-lazy-dog-1.1.2-mc1.20.6.jar) | ⚙ |
| **1.20.5** | >=1.4.141 | 21 | [`super-lazy-dog-1.1.2-mc1.20.5.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.20.5/super-lazy-dog-1.1.2-mc1.20.5.jar) | ⚙ |
| **1.20.4** | >=1.4.128 | 17 | [`super-lazy-dog-1.1.2-mc1.20.4.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.20.4/super-lazy-dog-1.1.2-mc1.20.4.jar) | ⚙ |
| **1.20.3** | >=1.4.128 | 17 | [`super-lazy-dog-1.1.2-mc1.20.3.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.20.3/super-lazy-dog-1.1.2-mc1.20.3.jar) | ⚙ |
| **1.20.2** | >=1.4.119 | 17 | [`super-lazy-dog-1.1.2-mc1.20.2.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.20.2/super-lazy-dog-1.1.2-mc1.20.2.jar) | ⚙ |
| **1.20.1** | >=1.4.112 | 17 | [`super-lazy-dog-1.1.2-mc1.20.1.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.20.1/super-lazy-dog-1.1.2-mc1.20.1.jar) | ✅ |
| **1.20** | >=1.4.112 | 17 | [`super-lazy-dog-1.1.2-mc1.20.jar`](https://github.com/nobody08243/super-lazy-dog/releases/download/v1.1.2-mc1.20/super-lazy-dog-1.1.2-mc1.20.jar) | ⚙ |

## 依赖

| 名称 | 版本 | 说明 |
| --- | --- | --- |
| Minecraft | 1.21.11 | |
| Fabric Loader | ≥ 0.18.2 | |
| Fabric Carpet | 1.21.11 对应的 1.4.194 及以上 | 规则靠 Carpet 注册和切换 |
| Fabric API | 不需要 | 本模组不依赖 |
| Java | 21 及以上 | |

## 安装

1. 装好对应 Minecraft 1.21.11 的 Fabric Loader 和 Fabric Carpet。
2. 把对应你游戏版本的那个 jar（见[下载](#下载)，例如 `super-lazy-dog-1.1.2-mc1.21.11.jar`）放进 `mods` 文件夹。
3. 启动游戏 / 服务器，用 `/carpet` 命令开关规则（见[命令](#命令)）。

所有规则都是服务端逻辑（单人游戏里由内置服务端执行）。模组没有任何渲染、HUD 和网络包，在服务器上玩时只需要装在服务端。

## 规则一览（默认全部 `false`）

| 规则名 | 显示名 | 作用 |
| --- | --- | --- |
| `waterloggedBlocksBlastable` | 含水方块可以被炸掉 | 含水方块被爆炸炸到时不再被里面的水挡住（原版水的爆炸抗性是 100，会把爆炸能量吃光），和其他方块一样被炸掉 |
| `obsidianBlastResistanceOne` | 黑曜石爆炸抗性改为 1 | 黑曜石、哭泣的黑曜石的爆炸抗性从 1200 变成 1，TNT 能炸掉它们 |
| `ancientDebrisBlastResistanceOne` | 远古残骸爆炸抗性改为 1 | 远古残骸（下界残骸）的爆炸抗性从 1200 变成 1，TNT 能炸掉它 |
| `lavaWaterNoStone` | 流动岩浆水平碰水不生成圆石 | 流动岩浆的前后左右碰到水时不再变成圆石。水在流动岩浆正上方时仍会变成圆石；黑曜石、石头、玄武岩照原版生成 |
| `buddingAmethystGhost` | 紫水晶母岩幽灵化（liuyuexiaoyu1） | 紫水晶母岩变成幽灵方块 |
| `trialSpawnerGhost` | 试炼刷怪笼幽灵化（liuyuexiaoyu1） | 试炼刷怪笼变成幽灵方块 |
| `vaultGhost` | 宝库幽灵化（liuyuexiaoyu1） | 宝库变成幽灵方块（普通宝库和不祥宝库共用一个开关） |
| `reinforcedDeepslateGhost` | 强化深板岩幽灵化（liuyuexiaoyu1） | 强化深板岩变成幽灵方块 |
| `endPortalFrameGhost` | 末地传送门框架幽灵化（liuyuexiaoyu1） | 末地传送门框架变成幽灵方块，上面可以放铁轨、红石粉 |
| `endPortalGhost` | 末地传送门幽灵化（liuyuexiaoyu1） | 末地传送门方块变成幽灵方块：活塞能顶穿，玩家以外的实体穿过去不传送；玩家照原版被传送 |

### 幽灵方块的效果

幽灵方块看起来还在原地，但：

- **玩家以外的实体**（生物、掉落物、弹射物、下落方块……）直接穿过去；玩家照常会撞到，也能站在上面。
- **活塞能穿过去**：活塞直接推进方块所在的位置，约 1 秒（20 tick）后方块原样放回，方块实体里的数据（宝库战利品表、试炼刷怪笼状态等）一起保留。
- **玩家挖不动**（挖掘速度 -1）。
- **炸不掉**（爆炸抗性 1200，和黑曜石一样）。
- **不导红石**。
- **对支撑判定算完整方块**：幽灵方块回答「支撑面」查询时按满格方块算，铁轨、红石粉、火把、按钮等都能放在上面且不掉（原版框架只有 13/16 高、末地传送门方块完全没有碰撞，都撑不住）；活塞把幽灵方块顶掉、等它放回的那约 1 秒也算撑住。

6 种方块各有一个开关，互不影响。

### 岩浆与水（`lavaWaterNoStone`）

| 情形 | 规则关（原版） | 规则开 |
| --- | --- | --- |
| 流动岩浆**前后左右**贴着水 | 圆石 | 不生成圆石，岩浆保持岩浆、水保持水 |
| 水在流动岩浆**正上方** | 圆石 | 圆石（不变） |
| 岩浆源贴着水 | 黑曜石 | 黑曜石（不变） |
| 岩浆流到水上方 | 水变石头 | 水变石头（不变） |
| 灵魂土 + 蓝冰 + 岩浆 | 玄武岩 | 玄武岩（不变） |

两种流体照常流进空气，只去掉了「流动岩浆水平贴水 → 圆石」这一条。

## 命令

10 条规则注册在 Carpet 主管理器里，所以 `/carpet`、`/carpet list`、`/carpet <规则名> <值>` 和别的 Carpet 附属模组一样能用。另外还有一个只看本模组规则的过滤入口 `/carpet super-lazy-dog`：

```
/carpet super-lazy-dog                          # 只看本模组当前被改过的规则
/carpet super-lazy-dog list                     # 只列本模组全部 10 条规则
/carpet super-lazy-dog <规则名>                 # 看这条规则的说明和当前值
/carpet super-lazy-dog <规则名> true|false      # 切换（临时，重启世界/服务器后失效；聊天栏会出 [Change permanently?]）
/carpet super-lazy-dog setDefault <规则名> true # 设为永久
/carpet super-lazy-dog removeDefault <规则名>   # 取消永久
```

- `/super-lazy-dog ...` 是等价的别名。
- 需要 OP 权限（单人游戏要在开档时开作弊）；规则名可以按 Tab 补全。
- 永久设置：走 `/carpet` 的写进 `carpet.conf`，走 `/carpet super-lazy-dog` 的写进 `super-lazy-dog.conf`，两个文件都在存档文件夹里。

例：`/carpet super-lazy-dog buddingAmethystGhost true`

## 关掉开关 = 完全原版

所有效果都是运行时按开关判断（Mixin 里读开关，不修改方块属性字段、不动注册表），所以：

- 任何时刻把开关关掉，方块立刻恢复原版行为（爆炸抗性、挖掘速度、碰撞箱、活塞行为、导红石全部按原版走）；
- 不装本模组，或者所有开关都关着时，游戏里不会有任何区别。

### 实测

用成品 jar 在服务端逐项测过（关 / 开对比）：

| 场景 | 关 | 开 |
| --- | --- | --- |
| TNT 炸含水台阶 | 台阶存活（原版水吸收爆炸） | 台阶被炸毁 |
| TNT 炸黑曜石 / 哭泣的黑曜石 | 存活 | 两个都被炸毁（`obsidianBlastResistanceOne`） |
| TNT 炸远古残骸 | 存活 | 被炸毁（`ancientDebrisBlastResistanceOne`） |
| TNT 炸紫水晶母岩 | 被炸毁（原版） | 存活（抗性 1200） |
| 沙子落在紫水晶母岩 / 试炼刷怪笼 / 宝库 / 强化深板岩 / 末地传送门框架上 | 停在方块上方 | 穿过去落到地面 |
| 活塞推紫水晶母岩 / 宝库 | 推不动 | 直接穿过，收回约 1 秒后方块和方块实体数据原样放回 |
| 末地传送门框架上放铁轨 | 掉下来（框架只有 13/16 高） | 不掉，活塞穿过框架时也不掉（仅 `endPortalFrameGhost`） |
| 流动岩浆**水平**贴着水 | 变成圆石 | 保持岩浆（不生成圆石），水也保持水 |
| 水在流动岩浆**正上方** | 变成圆石 | 变成圆石（不变） |
| 岩浆源贴着水 | 变成黑曜石 | 变成黑曜石（不变） |
| 岩浆流到水上方 | 水变成石头 | 水变成石头（不变） |
| 灵魂土 + 蓝冰 + 岩浆 | 变成玄武岩 | 变成玄武岩（不变） |

## 已知限制

- 活塞穿过时的保护记录只存在内存里：约 1 秒后放回；如果服务器正好在这 1 秒内关闭，被移走的方块不会自动放回。
- 幽灵方块只有上面 6 种方块；紫水晶芽 / 紫水晶簇不算在内。
- `lavaWaterNoStone` 只管「流动岩浆水平贴水 → 圆石」；水在流动岩浆正上方、黑曜石、石头、玄武岩的生成逻辑全部走原版。
- 该开关打开时，岩浆格不会被侧面或上方流来的水替换掉（两处兜底；原版是靠先凝固成圆石挡住这一步的），岩浆和水照常流进空气。

## 从源码构建

每次推送都会在 GitHub Actions 上构建（Ubuntu、JDK 25、Gradle 9.8.2），工作流见 [`.github/workflows/build.yml`](.github/workflows/build.yml)；构建完会跑 `scripts/check_jar.py` 检查产物（fabric.mod.json 字段、9 个 Mixin 类、中英文 lang 两套前缀的键一致、LICENSE 和图标是否打进包里）。

```
cd super-lazy-dog-1.1.1
export JAVA_HOME=<JDK 21+>
export PATH=<Gradle 9.8.2+>/bin:$JAVA_HOME/bin:$PATH
gradle build --console=plain
```

产物在 `build/libs/super-lazy-dog-1.1.1.jar`（`-sources.jar` 不用装）。`libs/` 里是编译用的 Carpet jar，属于 Carpet 自己的文件（遵循 Carpet 的协议），只在构建时需要。

### 多版本构建

同一份源码可构建 Minecraft 1.21 … 26.4.1。各版本差异全在 `gradle.properties`：`minecraft_version`、`carpet_version`（`libs/` 里的 jar，来自 [Carpet maven](https://masa.dy.fi/maven/carpet/fabric-carpet/)）、`minecraft_depends` / `carpet_depends`、`java_version`、`mc_unobfuscated`。

- **1.20.x**：Loom 插件 `fabric-loom-remap` + Mojang mappings，`java_version=17`（1.20–1.20.4）或 `21`（1.20.5/1.20.6）。把 `src-mc120/` 覆盖到 `src/main/`（1.20–1.20.4）或 `src-mc1205/`（1.20.5+）：1.20.x 没有试炼刷怪笼和宝库方块，`SldSettings` / `SldBlockCompat` 去掉那两条规则（7 条而不是 9 条），1.20–1.20.4 还要用旧的 `BlockEntity.saveWithFullMetadata()` / `loadStatic(pos, state, nbt)` 签名，mixin 配置用 `JAVA_17`（1.20.5+ 仍是 `JAVA_21`）。
- **1.21.x**：Loom 插件 `fabric-loom-remap`，Mojang mappings，`java_version=21`。
- **26.1 / 26.2**：`mc_unobfuscated=true`（26.x 的 MC 不混淆，不需要 mappings）+ Loom 插件 `fabric-loom`，`java_version=25`，但 API 还是 1.21.x 那套（旧的流体 / 活塞反应签名）。
- **26.3 及以上**：同样的不混淆构建，再把 `src-mc26/` 覆盖到 `src/main/` —— 这 3 个 mixin 跟随 26.3 的 API（`PushReaction.POPPED`、`FluidState` 版 `canPassThrough` / `canBeReplacedWith`、没有 `Fluid.isSame`）。

移植到其他 Minecraft 版本：看 [PORTING.md](PORTING.md)。版本号在 `gradle.properties`，方块引用在 `SldBlockCompat`，Mixin 注入点在移植文档里列了清单。

## 目录结构

```
super-lazy-dog-1.1.1/
├── build.gradle / gradle.properties      版本号、MC 版本、Carpet 版本都在这里
├── libs/fabric-carpet-1.21.11-1.4.194+v251223.jar   编译用 Carpet 本体
├── docs/cover.png                        模组封面 / 图标
├── PORTING.md                            移植到新 MC 版本的步骤
└── src/main/
    ├── java/com/superlazydog/
    │   ├── SuperLazyDogMod.java          入口：注册 Carpet 扩展
    │   ├── SldExtension.java             CarpetExtension：注册规则 + 读取 lang + 命令镜像
    │   ├── SldSettings.java              10 条规则的开关（默认全 false）
    │   ├── compat/SldBlockCompat.java    唯一直接点名具体方块的地方
    │   ├── ghost/GhostRestore.java       活塞穿过幽灵方块后的「原样放回」
    │   └── mixins/                       9 个 Mixin（见 PORTING.md）
    └── resources/
        ├── fabric.mod.json
        ├── super-lazy-dog.mixins.json
        └── assets/super-lazy-dog/{icon.png, lang/zh_cn.json, lang/en_us.json}
```

## 内容来源 / 致谢

本模组哪部分内容改自哪里：

| 本模组的内容 | 改自 | 作者 / 来源 |
| --- | --- | --- |
| 6 个幽灵方块规则（`buddingAmethystGhost`、`trialSpawnerGhost`、`vaultGhost`、`reinforcedDeepslateGhost`、`endPortalFrameGhost`、`endPortalGhost`）：玩家以外的实体和活塞可穿过、挖不动、炸不掉、不导红石，以及「活塞穿过后把方块原样放回」的机制（`GhostRestore`） | [Carpet-Igny-Addition](https://github.com/liuyuexiaoyu1/Carpet-Igny-Addition) 的 `transparentNightmarishBlock` 规则 | **liuyuexiaoyu1**（GitHub） |
| 图标 / 封面（`docs/cover.png`、`assets/super-lazy-dog/icon.png`） | Fabric Carpet 的图标（`assets/carpet/icon.png`），在右上角加了一枚黑白「lazy」徽标 | Fabric Carpet 作者 gnembon 及贡献者；徽标由 nobody08243 & AI 绘制 |
| 其余全部内容：`waterloggedBlocksBlastable`、`obsidianBlastResistanceOne`、`ancientDebrisBlastResistanceOne`、`lavaWaterNoStone`、`/carpet super-lazy-dog` 命令视图、中英文翻译 | 本模组原创 | nobody08243 & AI |

- 5 个幽灵规则的显示名里带上了参考作者的 GitHub 名字，例如「紫水晶母岩幽灵化（liuyuexiaoyu1）」。
- 幽灵末地传送门框架上铁轨不掉（`BaseRailBlockMixin`）是本模组自己加的，参考模组里没有这条。
- 必需的前置模组（没有打进本模组的 jar）：[Fabric Carpet](https://github.com/gnembon/fabric-carpet)（作者 gnembon 及贡献者）——规则靠 Carpet 注册和切换；`libs/` 里的那份只在编译时用。
