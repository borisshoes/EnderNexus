<div align="center">

<img src="src/main/resources/assets/endernexus/icon.png" alt="Ender Nexus" width="160">

# Ender Nexus

**Homes, warps, spawn, TPA and random teleports in one configurable mod.<br/>All Server-Sided; Players don't need any mods.**

[![Modrinth Downloads](https://img.shields.io/modrinth/dt/QfXOzeIK?style=for-the-badge&logo=modrinth&logoColor=white&label=Modrinth&color=00AF5C)](https://modrinth.com/mod/ender-nexus)
[![CurseForge Downloads](https://img.shields.io/curseforge/dt/1331021?style=for-the-badge&logo=curseforge&logoColor=white&label=CurseForge&color=F16436)](https://www.curseforge.com/minecraft/mc-mods/ender-nexus-fabric-teleports)
[![Minecraft Version](https://img.shields.io/modrinth/game-versions/QfXOzeIK?style=for-the-badge&label=Minecraft&color=B13BDB)](https://modrinth.com/mod/ender-nexus/versions)
[![Latest Release](https://img.shields.io/github/v/release/borisshoes/EnderNexus?style=for-the-badge&label=Release&color=B13BDB)](https://github.com/borisshoes/EnderNexus/releases/latest)

[![Discord](https://img.shields.io/discord/1403978074550439966?style=for-the-badge&logo=discord&logoColor=white&label=Discord&color=5865F2)](https://discord.gg/dTKPeNEg6r)
[![Donate](https://img.shields.io/badge/Support-Donate-EA4AAA?style=for-the-badge)](https://borisshoes.net/donate)
[![Requires Fabric API](https://img.shields.io/badge/Requires-Fabric_API-DBD0B4?style=for-the-badge)](https://modrinth.com/mod/fabric-api)
[![Server-side](https://img.shields.io/badge/Environment-Server--side-C65135?style=for-the-badge)](#installation)

</div>

Ender Nexus gives a Fabric server the teleport commands players expect: homes, server warps, a spawn command, teleport requests between players and random teleports. Each feature can be turned off on its own, and every kind of teleport has its own warmup and cooldown. It only needs to be installed on the server.

## Contents
- [Features](#features)
- [Getting Started](#getting-started)
- [Installation](#installation)
- [Need a Server?](#need-a-server)
- [Commands](#commands)
- [Configuration](#configuration)
- [Permission Nodes](#permission-nodes)
- [Building from Source](#building-from-source)
- [Support and Contributing](#support-and-contributing)
- [Support My Work](#support-my-work)
- [Try My Other Mods!](#try-my-other-mods)
- [License](#license)

## Features
- **Homes.** Players save their own named homes with `/sethome` and return to them with `/home`. The number of homes each player can have is configurable.
- **Warps.** Admins create server-wide warps that every player can use with `/warp`.
- **Spawn.** `/spawntp` takes players to the world spawn. `/spawn` does the same unless [Carpet](https://modrinth.com/mod/carpet) is installed, since Carpet has its own `/spawn` command.
- **Teleport requests.** `/tpa` asks to teleport to another player, and `/tpahere` asks another player to come to you. Requests come with clickable accept and deny buttons in chat and expire on their own.
- **Random teleports.** `/rtp` sends a player to a random safe spot within a configurable distance range from the world spawn.
- **Warmups and cooldowns.** Every kind of teleport has its own warmup and cooldown. During a warmup the player has to stand still while a boss bar fills up, and moving starts the warmup over.
- **Turn off what you don't need.** Homes, warps, spawn, TPA, TPA Here and random teleports each have their own on/off setting, as do the boss bar, particles and sounds.
- **Built for servers.** No client mods, settings that can be changed without a restart, a permission node for every command and optional logging of every teleport.

## Getting Started
1. **Set a home.** `/sethome` saves your first home where you are standing. Give later homes a name, such as `/sethome base`.
2. **Go home.** `/home` takes you to your only home, or to `/home <name>` when you have several. Stand still until the boss bar fills.
3. **Visit a friend.** `/tpa <player>` asks to teleport to them. They click accept in chat or run `/tpaaccept`.
4. **Explore.** `/rtp` drops you at a random safe spot away from spawn.
5. **Use the server's warps.** `/warp <name>` takes you to a warp an admin has set up. Tab completion lists them.

## Installation
1. Install [Fabric Loader](https://fabricmc.net/use/server/) and [Fabric API](https://modrinth.com/mod/fabric-api) on your server.
2. Download Ender Nexus from [Modrinth](https://modrinth.com/mod/ender-nexus), [CurseForge](https://www.curseforge.com/minecraft/mc-mods/ender-nexus-fabric-teleports) or [GitHub Releases](https://github.com/borisshoes/EnderNexus/releases) and put the jar in the server's `mods` folder. Every other library the mod uses, including [BorisLib](https://github.com/borisshoes/BorisLib), is bundled in the jar.

Players do not need to install anything.

## Need a Server?
[![RealisticNode Server Hosting](https://raw.githubusercontent.com/borisshoes/ArcanaNovum/main/non-mod-resources/realistic_node.png)](https://realisticnode.com/boris)

I've partnered with **[RealisticNode](https://realisticnode.com/boris)** for Minecraft server hosting. As someone with 15 years of Server Hosting experience, I can say they do everything right: You know exactly what hardware you are paying for, their dashboard is modern and their prices are fair. I put their Ryzen 9 9950X plan through hell with a group of friends and it held up. Use code **`BORIS`** at checkout for **10% off**.

*Disclaimer: I do earn a commission anytime someone uses my link and code, so if you are looking to host a server for you and your friends and you want to support my work, this is one way to do so.*

## Commands
### Player Commands
* `/home [<name>]` Teleports you to a home. Without a name, it uses your only home, or the one named `main` when you have several.
* `/sethome [<name>]` Saves a home where you are standing. Your first home can be saved without a name and is called `main`.
* `/delhome [<name>]` Deletes a home. The name can be left out when you have only one home.
* `/warp <name>` Teleports you to a server warp.
* `/spawntp` Teleports you to the world spawn.
* `/spawn` The same as `/spawntp`. It is not registered when Carpet is installed.
* `/tpa <player>` Asks to teleport to a player.
* `/tpahere <player>` Asks a player to teleport to you.
* `/tpaaccept [<player>]` Accepts a teleport request. The player can be left out when you only have one request.
* `/tpadeny [<player>]` Denies a teleport request.
* `/tpacancel [<player>]` Cancels a teleport request you have sent.
* `/rtp` Teleports you to a random safe spot between `rtpMinRange` and `rtpMaxRange` blocks from the world spawn.
* `/randomtp` The same as `/rtp`.
* `/tpinterrupt` Cancels the teleport you are currently charging.

A teleport is cancelled if the player dies while charging it.

### Admin Commands
* `/setwarp <name>` Creates a warp where you are standing.
* `/delwarp <name>` Deletes a warp.
* `/endernexus cleanse` Cancels every teleport that is currently charging. Use it if a player gets stuck with a boss bar that does not clear.

## Configuration
Settings are stored in `config/EnderNexus.properties`. They can also be viewed and changed in game, where changes take effect immediately and are saved.

* `/endernexus` Lists all settings.
* `/endernexus <setting> [value]` Shows a setting, or changes it if a value is given.
* `/endernexus reset <setting>` Resets a setting to its default.
* `/endernexus resetAll` Resets every setting to its default.

Warmups, cooldowns and the TPA timeout are in seconds, and the random teleport ranges are in blocks.

| Setting | Default | Description |
|---|---|---|
| `homes` | `true` | Whether homes are enabled. |
| `homesMax` | `2` | The most homes each player can have. At least 1. |
| `homesWarmup` | `5` | How long a player stands still before teleporting home. |
| `homesCooldown` | `90` | How long a player waits between teleports home. |
| `warps` | `true` | Whether warps are enabled. |
| `warpsWarmup` | `5` | How long a player stands still before warping. |
| `warpsCooldown` | `60` | How long a player waits between warps. |
| `spawn` | `true` | Whether `/spawntp` and `/spawn` are enabled. |
| `spawnWarmup` | `5` | How long a player stands still before teleporting to spawn. |
| `spawnCooldown` | `60` | How long a player waits between teleports to spawn. |
| `tpas` | `true` | Whether `/tpa` is enabled. |
| `tpaheres` | `true` | Whether `/tpahere` is enabled. |
| `tpaWarmup` | `10` | How long the teleporting player stands still after a request is accepted. |
| `tpaCooldown` | `120` | How long a player waits between teleports by request. |
| `tpaTimeout` | `60` | How long a teleport request waits for an answer. |
| `randomtps` | `true` | Whether random teleports are enabled. |
| `rtpWarmup` | `10` | How long a player stands still before a random teleport. |
| `rtpCooldown` | `600` | How long a player waits between random teleports. |
| `rtpMinRange` | `250` | The smallest distance from the world spawn a random teleport can land. |
| `rtpMaxRange` | `1000` | The largest distance from the world spawn a random teleport can land. |
| `bossbar` | `true` | Whether a boss bar shows the warmup. |
| `particles` | `true` | Whether teleports show particles. |
| `sound` | `true` | Whether teleports play a sound. |
| `commandLogging` | `false` | Whether every teleport is logged to the server console, with its destination coordinates and dimension. |

## Permission Nodes
Ender Nexus uses Fabric API's permission API for command permissions, so it works with permission mods like LuckPerms. The node names are the same as before Minecraft 26.4, so existing grants keep working. Each node has a fallback vanilla permission level for servers without a permissions mod.

### Player Commands
| Node | Default | Description |
|------|---------|-------------|
| `endernexus.home` | `ALL` | Teleport to a home with `/home` |
| `endernexus.sethome` | `ALL` | Save a home with `/sethome` |
| `endernexus.delhome` | `ALL` | Delete a home with `/delhome` |
| `endernexus.warp` | `ALL` | Teleport to a warp with `/warp` |
| `endernexus.spawntp` | `ALL` | Teleport to spawn with `/spawntp` and `/spawn` |
| `endernexus.tpa` | `ALL` | Send a teleport request with `/tpa` |
| `endernexus.tpahere` | `ALL` | Send a teleport here request with `/tpahere` |
| `endernexus.tpaaccept` | `ALL` | Accept a teleport request |
| `endernexus.tpadeny` | `ALL` | Deny a teleport request |
| `endernexus.tpacancel` | `ALL` | Cancel a teleport request you have sent |
| `endernexus.rtp` | `ALL` | Random teleport with `/rtp` and `/randomtp` |
| `endernexus.tpinterrupt` | `ALL` | Cancel a charging teleport with `/tpinterrupt` |

`/tpaaccept`, `/tpadeny` and `/tpacancel` check their node when they run rather than hiding the command, so the clickable buttons in chat always reach the command.

### Admin Commands
| Node | Default | Description |
|------|---------|-------------|
| `endernexus.setwarp` | `GAMEMASTERS` | Create a warp with `/setwarp` |
| `endernexus.delwarp` | `GAMEMASTERS` | Delete a warp with `/delwarp` |
| `endernexus.cleanse` | `GAMEMASTERS` | Cancel every charging teleport with `/endernexus cleanse` |

`/endernexus cleanse` is part of the `/endernexus` config command, so it also needs `endernexus.config`.

### Config Commands
| Node | Default | Description |
|------|---------|-------------|
| `endernexus.config` | `GAMEMASTERS` | List all config values |
| `endernexus.config.<name>.get` | `GAMEMASTERS` | Read a specific config value |
| `endernexus.config.<name>.set` | `GAMEMASTERS` | Change or reset a specific config value |
| `endernexus.config.reset_all` | `GAMEMASTERS` | Reset every config value to its default |

`<name>` is the setting's name in lower case. For example, the nodes for `homesMax` are `endernexus.config.homesmax.get` and `endernexus.config.homesmax.set`.

## Building from Source
Building requires JDK 25.

```bash
./gradlew build
```

The mod jar is written to `build/libs/`. The build also runs the unit tests.

## Support and Contributing
- Questions and discussion: [Discord](https://discord.gg/dTKPeNEg6r)
- Bug reports and suggestions: [GitHub Issues](https://github.com/borisshoes/EnderNexus/issues)
- Pull requests are welcome. Each supported Minecraft version has its own branch, so please target the one you are working on.
- Translations are welcome. The language files are in `src/main/resources/assets/endernexus/lang`.

## Support My Work
Ender Nexus and all of my other mods are free and will stay that way. I make them in my spare time, so if they have been useful to you or your server and you would like to help keep development going, you can chip in at [borisshoes.net/donate](https://borisshoes.net/donate). Supporters get access to special skins in [Arcana Novum](https://modrinth.com/mod/arcana-novum), along with a special role and channel on the [Discord](https://discord.gg/dTKPeNEg6r). Every bit is always appreciated.

## Try My Other Mods!
All server-side Fabric mods — no client installation required.

| | Mod | Description | Links |
|:---:|---|---|---|
| <img src="https://cdn.modrinth.com/data/9J7sCd3t/e6ce366187de25be0efc7ecc736fc27f05452888_96.webp" alt="Arcana Novum" width="64"> | **Arcana Novum** | Minecraft's biggest server-side magic mod: powerful items, multiblock structures, custom bosses and deep lore. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/ArcanaNovum) [![Modrinth](https://img.shields.io/badge/Modrinth-00AF5C?logo=modrinth&logoColor=white)](https://modrinth.com/mod/arcana-novum) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/arcana-novum) |
| <img src="https://cdn.modrinth.com/data/xHHbHfVj/c6c224a3d8068cfb9b054e2a03eb9704906dd8cb_96.webp" alt="Ancestral Archetypes" width="64"> | **Ancestral Archetypes** | A highly configurable, Origins-style mod that lets players pick a mob to gain unique abilities! | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/AncestralArchetypes) [![Modrinth](https://img.shields.io/badge/Modrinth-00AF5C?logo=modrinth&logoColor=white)](https://modrinth.com/mod/ancestral-archetypes) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/ancestral-archetypes) |
| <img src="https://cdn.modrinth.com/data/Z63eULDV/dae01789d609498b8f1637ab31d8fe20b6108020_96.webp" alt="Fabric Mail" width="64"> | **Fabric Mail** | An in-game virtual mailbox system for sending packages and messages between online and offline players. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/fabric-mail/) [![Modrinth](https://img.shields.io/badge/Modrinth-00AF5C?logo=modrinth&logoColor=white)](https://modrinth.com/mod/fabric-mail) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/fabric-mail) |
| <img src="https://cdn.modrinth.com/data/u40ARaBc/028062616fc2fb729afdbdc697d60f93ff61a918_96.webp" alt="Fabric Trade" width="64"> | **Fabric Trade** | Adds /trade, a secure player-to-player trading interface. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/fabric-trade/) [![Modrinth](https://img.shields.io/badge/Modrinth-00AF5C?logo=modrinth&logoColor=white)](https://modrinth.com/mod/fabric-trade) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/fabric-trade) |
| <img src="https://cdn.modrinth.com/data/WdlqG9Gd/a401b9bf08c33d85c907025d6689c657b5168508_96.webp" alt="Limited AFK" width="64"> | **Limited AFK** | AFK detection and management with configurable kick thresholds for servers. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/LimitedAFK/) [![Modrinth](https://img.shields.io/badge/Modrinth-00AF5C?logo=modrinth&logoColor=white)](https://modrinth.com/mod/limited-afk) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/limited-afk) |
| <img src="https://cdn.modrinth.com/data/klpvLefw/97afbda2e56c3f14e04d0f9e0e1fe99db6bd2f27_96.webp" alt="Links in Chat" width="64"> | **Links in Chat** | Makes URLs posted in chat clickable. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/fabric-linksinchat/) [![Modrinth](https://img.shields.io/badge/Modrinth-00AF5C?logo=modrinth&logoColor=white)](https://modrinth.com/mod/links-in-chat) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/links-in-chat) |
| <img src="https://cdn.modrinth.com/data/C5TrjUEt/dc939ba47afafd637182bff0e566a80173d94c12_96.webp" alt="PulseNet" width="64"> | **PulseNet** | A networking optimization mod that uses packet batching and other optimizations. Fully compatible with Krypton. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/Pulse-MC/PulseNet) [![Modrinth](https://img.shields.io/badge/Modrinth-00AF5C?logo=modrinth&logoColor=white)](https://modrinth.com/mod/pulsenet) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/pulsenet) |

## License
Ender Nexus is licensed under the [Open Software License 3.0](LICENSE).

By using this project in any form, you hereby give your "express assent" for the terms of the license of this project, and acknowledge that I, BorisShoes, have fulfilled my obligation under the license to "make a reasonable effort under the circumstances to obtain the express assent of recipients to the terms of this License."
