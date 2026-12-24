# Super Lazy Dog

![Build](https://github.com/nobody08243/super-lazy-dog/actions/workflows/build.yml/badge.svg)

**English** | [简体中文](README.zh-CN.md)

![cover](docs/cover.png)

Minecraft **1.21.11** · Fabric · **Carpet add-on**

Author: **nobody08243 & AI** · License: MIT

A small Carpet add-on that packs 10 independent rules for the "annoying" blocks: blast waterlogged blocks, blow up obsidian and ancient debris, let flowing lava meet water sideways without cobblestone, or turn 5 unbreakable blocks into ghost blocks. Every rule is **off by default** and every effect is checked at runtime, so switching a rule off gives you 100 % vanilla behaviour again.

> **What is adapted from someone else:** the 6 ghost-block rules (`buddingAmethystGhost`, `trialSpawnerGhost`, `vaultGhost`, `reinforcedDeepslateGhost`, `endPortalFrameGhost`, `endPortalGhost`) and the piston-restore mechanism are adapted from the `transparentNightmarishBlock` rule of [Carpet-Igny-Addition](https://github.com/liuyuexiaoyu1/Carpet-Igny-Addition) by GitHub author **liuyuexiaoyu1**; those rules carry the author's name in their display name. Everything else (blast rules, lava/water rule, commands, translations) is original work for this mod. Full table: [Credits & attribution](#credits--attribution).

## Download

Every build has the same set of rules — pick the file that matches your Minecraft version (newest first). Clicking the file name downloads it directly.

1.20.x has no trial spawner / vault blocks, so the 1.20.x builds ship 8 rules (`trialSpawnerGhost` and `vaultGhost` are absent); 1.21+ ships 10.

| Minecraft | Fabric Carpet | Java | Download | Runtime test |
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

## Requirements

| Component | Version | Notes |
| --- | --- | --- |
| Minecraft | 1.21.11 | |
| Fabric Loader | ≥ 0.18.2 | |
| Fabric Carpet | 1.4.194 or newer for 1.21.11 | rules are registered through Carpet and toggled with Carpet commands |
| Fabric API | not required | the mod does not depend on it |
| Java | 21 or newer | |

## Installation

1. Install Fabric Loader and Fabric Carpet for Minecraft 1.21.11.
2. Put the jar for your Minecraft version (see [Download](#download), e.g. `super-lazy-dog-1.1.2-mc1.21.11.jar`) into your `mods` folder.
3. Start the game / server and toggle rules with the `/carpet` commands (see [Commands](#commands)).

All rules are server-side logic (in single-player the integrated server runs them). The mod adds no rendering, no HUD and no network packets, so on a server it only has to be installed on the server side.

## Rules

All 10 rules default to `false`.

| Rule | Display name | What it does |
| --- | --- | --- |
| `waterloggedBlocksBlastable` | Waterlogged Blocks Can Be Blasted | Waterlogged blocks are destroyed by TNT and other explosions like normal blocks — the water inside no longer shields them (vanilla takes water's blast resistance of 100, which eats the whole explosion) |
| `obsidianBlastResistanceOne` | Obsidian Blast Resistance = 1 | Obsidian and crying obsidian blast resistance becomes 1 instead of 1200, so TNT can destroy them |
| `ancientDebrisBlastResistanceOne` | Ancient Debris Blast Resistance = 1 | Ancient debris blast resistance becomes 1 instead of 1200, so TNT can destroy it |
| `lavaWaterNoStone` | Flowing Lava Next to Water Makes No Cobblestone | Flowing lava no longer turns into cobblestone when water touches it from the side. Water above flowing lava still makes cobblestone; obsidian, stone and basalt are made as in vanilla |
| `buddingAmethystGhost` | Ghost Budding Amethyst (liuyuexiaoyu1) | Budding amethyst becomes a ghost block |
| `trialSpawnerGhost` | Ghost Trial Spawner (liuyuexiaoyu1) | Trial spawner becomes a ghost block |
| `vaultGhost` | Ghost Vault (liuyuexiaoyu1) | Vault becomes a ghost block (covers both the normal vault and the ominous vault) |
| `reinforcedDeepslateGhost` | Ghost Reinforced Deepslate (liuyuexiaoyu1) | Reinforced deepslate becomes a ghost block |
| `endPortalFrameGhost` | Ghost End Portal Frame (liuyuexiaoyu1) | End portal frame becomes a ghost block, and rails can sit on top of it |
| `endPortalGhost` | Ghost End Portal (liuyuexiaoyu1) | End portal block becomes a ghost block: pistons pass through, entities other than the player pass through without being teleported; players are still teleported as in vanilla |

### Ghost blocks

A ghost block still looks the same and stays where it is, but:

- **Entities other than the player** (mobs, items, projectiles, falling blocks, …) pass straight through it; the player still collides with it normally and can stand on it.
- **Pistons pass through it**: the piston pushes into the block's space, and about 1 second (20 ticks) later the block is put back exactly as it was, including block-entity data (vault loot tables, trial spawner state, …).
- **Cannot be mined** by the player (destroy speed -1).
- **Cannot be blown up** (blast resistance 1200, the same as obsidian).
- **Does not conduct redstone**.
- **Count as full blocks for support**: ghost blocks answer "sturdy face" queries like a full block, so rails, redstone dust, torches, buttons etc. can be placed on top and stay (the ghost end portal frame is only 13/16 high and the ghost end portal has no collision at all in vanilla); this also holds for the ~1 s while a piston has pushed a ghost block out and it is waiting to be restored.

Each of the 6 blocks has its own switch and they do not affect each other.

### Lava + water behaviour (`lavaWaterNoStone`)

| Situation | Rule off (vanilla) | Rule on |
| --- | --- | --- |
| Flowing lava touches water from the side | Cobblestone | Nothing happens: lava stays lava, water stays water |
| Water directly above flowing lava | Cobblestone | Cobblestone (unchanged) |
| Lava source touches water | Obsidian | Obsidian (unchanged) |
| Lava flows down onto water | That water turns into stone | Stone (unchanged) |
| Soul soil + blue ice + lava | Basalt | Basalt (unchanged) |

Both fluids keep flowing into air normally; only the sideways flowing-lava → cobblestone conversion is removed.

## Commands

The 10 rules are registered into Carpet's main settings manager, so `/carpet`, `/carpet list` and `/carpet <rule> <value>` work exactly like for any other Carpet add-on. In addition the mod provides a filtered view under `/carpet super-lazy-dog` that lists only this mod's rules:

```
/carpet super-lazy-dog                          # only the rules of this mod that are currently modified
/carpet super-lazy-dog list                     # all 10 rules of this mod
/carpet super-lazy-dog <rule>                   # description and current value of one rule
/carpet super-lazy-dog <rule> true|false        # toggle (temporary until world/server restart; chat offers [Change permanently?])
/carpet super-lazy-dog setDefault <rule> true   # make the value permanent
/carpet super-lazy-dog removeDefault <rule>     # undo the permanent value
```

- `/super-lazy-dog ...` is an equivalent alias.
- Op permission is required (enable cheats in single-player).
- Rule names tab-complete.
- Permanent values: set through `/carpet` they go to `carpet.conf`, set through `/carpet super-lazy-dog` they go to `super-lazy-dog.conf` (both in the world folder).

Example: `/carpet super-lazy-dog buddingAmethystGhost true`

## Turning everything off = vanilla

Every effect is evaluated at runtime from the rule switches (the mixins read the switches; no block properties or registries are modified), so:

- switching a rule off restores vanilla behaviour immediately (blast resistance, destroy speed, collision shape, piston behaviour, redstone);
- with the mod removed, or with every rule off, the game behaves exactly like vanilla.

### Verified behaviour

Tested on a dedicated server with the built jar, rule off vs. rule on:

| Scenario | Off | On |
| --- | --- | --- |
| TNT next to a waterlogged slab | slab survives (vanilla water absorbs the blast) | slab destroyed |
| TNT next to obsidian / crying obsidian | survives | both destroyed (`obsidianBlastResistanceOne`) |
| TNT next to ancient debris | survives | destroyed (`ancientDebrisBlastResistanceOne`) |
| TNT next to budding amethyst | destroyed (vanilla) | survives (resistance 1200) |
| Sand falling onto budding amethyst / trial spawner / vault / reinforced deepslate / end portal frame | rests on top | falls through to the ground |
| Piston pushing budding amethyst / vault | cannot push | passes through; block and block-entity data are restored ~1 s after the piston retracts |
| Rail on top of an end portal frame | pops off (frame is 13/16 high) | stays, even while a piston passes through the frame (`endPortalFrameGhost` only) |
| Flowing lava next to water (sideways) | cobblestone | lava stays lava, water stays water |
| Water above flowing lava | cobblestone | cobblestone (unchanged) |
| Lava source next to water | obsidian | obsidian (unchanged) |
| Lava flowing onto water | water turns into stone | stone (unchanged) |
| Soul soil + blue ice + lava | basalt | basalt (unchanged) |

## Known limitations

- Piston restore records live in memory only: the block comes back after about 1 second; if the server shuts down within that second, the moved block is not restored.
- Only the 5 blocks listed above can become ghost blocks; amethyst buds and clusters are not included.
- `lavaWaterNoStone` only changes the sideways flowing-lava → cobblestone conversion. Water above flowing lava, obsidian, stone and basalt stay vanilla.
- With the rule on, a lava cell is not replaced by water flowing in from the side or from above (two guards that vanilla would otherwise get for free from the cobblestone step); lava and water still flow into air normally.

## Building from source

Every push is built on GitHub Actions (Ubuntu, JDK 25, Gradle 9.8.2) by [`.github/workflows/build.yml`](.github/workflows/build.yml); the workflow runs the build and then `scripts/check_jar.py`, which checks the produced jar (fabric.mod.json fields, all 9 mixin classes, zh_cn/en_us key parity for both rule prefixes, LICENSE and icon packed).

```
cd super-lazy-dog-1.1.1
export JAVA_HOME=<JDK 21+>
export PATH=<Gradle 9.8.2+>/bin:$JAVA_HOME/bin:$PATH
gradle build --console=plain
```

The jar is written to `build/libs/super-lazy-dog-1.1.1.jar` (the `-sources.jar` is not needed). `libs/` holds the Carpet jar used for compiling — it is Carpet's own file (under Carpet's license) and is only needed to build.

### Multi-version builds

The same source builds for Minecraft 1.21 … 26.4.1. Everything that differs per version lives in `gradle.properties`: `minecraft_version`, `carpet_version` (the jar in `libs/`, from the [Carpet maven](https://masa.dy.fi/maven/carpet/fabric-carpet/)), `minecraft_depends` / `carpet_depends`, `java_version`, and `mc_unobfuscated`.

- **1.20.x**: Loom plugin `fabric-loom-remap` + Mojang mappings, `java_version=17` (1.20–1.20.4) or `21` (1.20.5/1.20.6). Copy `src-mc120/` over `src/main/` (1.20–1.20.4) or `src-mc1205/` (1.20.5+): Minecraft 1.20.x has no trial spawner / vault blocks, so `SldSettings` / `SldBlockCompat` drop those two rules (7 rules instead of 9), 1.20–1.20.4 also uses the older `BlockEntity.saveWithFullMetadata()` / `loadStatic(pos, state, nbt)` API and `JAVA_17` in the mixin config (1.20.5+ keeps `JAVA_21`).
- **1.21.x**: Loom plugin `fabric-loom-remap`, Mojang mappings, `java_version=21`.
- **26.1 / 26.2**: `mc_unobfuscated=true` (Minecraft 26.x is shipped unobfuscated — no mappings) with Loom plugin `fabric-loom`, `java_version=25`, but still the 1.21.x API (old fluid / push-reaction signatures).
- **26.3+**: same unobfuscated setup, plus copy `src-mc26/` over `src/main/` — those three mixins follow the 26.3 API (`PushReaction.POPPED`, `FluidState`-based `canPassThrough` / `canBeReplacedWith`, no `Fluid.isSame`).

Porting to another Minecraft version: see [PORTING.md](PORTING.md) (Chinese). Version numbers live in `gradle.properties`, block references in `SldBlockCompat`, and the mixin targets are listed in the porting guide.

## Project layout

```
super-lazy-dog-1.1.1/
├── build.gradle / gradle.properties      version numbers, MC version, Carpet version
├── libs/fabric-carpet-1.21.11-1.4.194+v251223.jar   Carpet jar used for compiling
├── docs/cover.png                       mod icon / cover
├── PORTING.md                           how to port to another MC version (Chinese)
└── src/main/
    ├── java/com/superlazydog/
    │   ├── SuperLazyDogMod.java         entry point: registers the Carpet extension
    │   ├── SldExtension.java            CarpetExtension: rule registration + lang + command mirror
    │   ├── SldSettings.java             the 9 rule switches (all default false)
    │   ├── compat/SldBlockCompat.java   the only place that names concrete blocks
    │   ├── ghost/GhostRestore.java      restores ghost blocks after a piston passes
    │   └── mixins/                      9 mixins (see PORTING.md)
    └── resources/
        ├── fabric.mod.json
        ├── super-lazy-dog.mixins.json
        └── assets/super-lazy-dog/{icon.png, lang/zh_cn.json, lang/en_us.json}
```

## Credits & attribution

Which part of this mod comes from where:

| Content in this mod | Adapted from | Author / source |
| --- | --- | --- |
| The 6 ghost-block rules (`buddingAmethystGhost`, `trialSpawnerGhost`, `vaultGhost`, `reinforcedDeepslateGhost`, `endPortalFrameGhost`, `endPortalGhost`): non-player entities and pistons pass through, cannot be mined or blown up, no redstone — plus the "put the block back after a piston passes" mechanism (`GhostRestore`) | the `transparentNightmarishBlock` rule of [Carpet-Igny-Addition](https://github.com/liuyuexiaoyu1/Carpet-Igny-Addition) | **liuyuexiaoyu1** (GitHub) |
| Icon / cover (`docs/cover.png`, `assets/super-lazy-dog/icon.png`) | Fabric Carpet's own icon (`assets/carpet/icon.png`), with a black-and-white "lazy" badge added on the top-right corner | Fabric Carpet by gnembon and contributors; badge by nobody08243 & AI |
| Everything else: `waterloggedBlocksBlastable`, `obsidianBlastResistanceOne`, `ancientDebrisBlastResistanceOne`, `lavaWaterNoStone`, the `/carpet super-lazy-dog` command view, translations | original work for this mod | nobody08243 & AI |

- The 6 ghost rules carry the reference author's GitHub name in their display name, e.g. `Ghost Budding Amethyst (liuyuexiaoyu1)`.
- Rails staying on top of the ghost end portal frame (`BaseRailBlockMixin`) is an addition of this mod, not part of the reference rule.
- Required dependency (not bundled in the jar): [Fabric Carpet](https://github.com/gnembon/fabric-carpet) by gnembon and contributors — rules are registered and toggled through Carpet. The copy under `libs/` is only used for compiling.
