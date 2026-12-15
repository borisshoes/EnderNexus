![Ender Nexus](https://media.forgecdn.net/avatars/thumbnails/1408/451/256/256/638912720263764058.png)

# Ender Nexus

**Homes, warps, spawn, TPA and random teleports in one configurable mod. All Server-Sided; Players don't need any mods.**

[![Minecraft Version](https://cf.way2muchnoise.eu/versions/Minecraft_1331021_latest.svg?badge_style=for_the_badge)](https://www.curseforge.com/minecraft/mc-mods/ender-nexus-fabric-teleports/files) [![Server-side](https://img.shields.io/badge/Environment-Server--side-C65135?style=for-the-badge)](https://www.curseforge.com/minecraft/mc-mods/ender-nexus-fabric-teleports/files) [![Requires Fabric API](https://img.shields.io/badge/Requires-Fabric_API-DBD0B4?style=for-the-badge)](https://www.curseforge.com/minecraft/mc-mods/fabric-api)

[![Discord](https://img.shields.io/discord/1403978074550439966?style=for-the-badge&logo=discord&logoColor=white&label=Discord&color=5865F2)](https://discord.gg/dTKPeNEg6r) [![Source](https://img.shields.io/badge/Source-GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/borisshoes/EnderNexus) [![Donate](https://img.shields.io/badge/Support-Donate-EA4AAA?style=for-the-badge)](https://borisshoes.net/donate)

## Features

- **Homes.** Players save their own named homes with `/sethome` and return to them with `/home`. The number of homes each player can have is configurable.
- **Warps.** Admins create server-wide warps that every player can use with `/warp`.
- **Spawn.** `/spawntp` takes players to the world spawn. `/spawn` does the same unless [Carpet](https://www.curseforge.com/minecraft/mc-mods/carpet) is installed, since Carpet has its own `/spawn` command.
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

## Server Setup

Install Fabric Loader and [Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api) on your server, then put the Ender Nexus jar in the `mods` folder. Every other library is bundled, and players do not need to install anything. Every feature is on by default, and the settings are in `config/EnderNexus.properties` or in game with `/endernexus`.

## Need a Server?

[![RealisticNode Server Hosting](https://raw.githubusercontent.com/borisshoes/ArcanaNovum/main/non-mod-resources/realistic_node_837x80.png)](https://realisticnode.com/boris)

I've partnered with **[RealisticNode](https://realisticnode.com/boris)** for Minecraft server hosting. As someone with 15 years of Server Hosting experience, I can say they do everything right: You know exactly what hardware you are paying for, their dashboard is modern and their prices are fair. I put their Ryzen 9 9950X plan through hell with a group of friends and it held up. Use code **`BORIS`** at checkout for **10% off**.

*Disclaimer: I do earn a commission anytime someone uses my link and code, so if you are looking to host a server for you and your friends and you want to support my work, this is one way to do so.*

## Commands

* `/home [<name>]`, `/sethome [<name>]` and `/delhome [<name>]` Teleport to, save and delete your homes.
* `/warp <name>` Teleports you to a server warp.
* `/spawntp` and `/spawn` Teleport you to the world spawn. `/spawn` is left to Carpet when Carpet is installed.
* `/tpa <player>` and `/tpahere <player>` Ask to teleport to a player, or ask a player to teleport to you.
* `/tpaaccept`, `/tpadeny` and `/tpacancel [<player>]` Answer or cancel teleport requests.
* `/rtp` and `/randomtp` Teleport you to a random safe spot.
* `/tpinterrupt` Cancels the teleport you are currently charging.

Admins create and delete warps with `/setwarp` and `/delwarp`. Every warmup, cooldown and feature switch can be viewed and changed in game with `/endernexus`, and every command has a Fabric API permission node with a vanilla permission level fallback.

The full reference is on GitHub: [commands](https://github.com/borisshoes/EnderNexus#commands), [configuration](https://github.com/borisshoes/EnderNexus#configuration) and [permission nodes](https://github.com/borisshoes/EnderNexus#permission-nodes).

## Try My Other Mods!

All server-side Fabric mods — no client installation required.

| | Mod | Description | Links |
|:---:|---|---|---|
| ![Arcana Novum](https://media.forgecdn.net/avatars/thumbnails/1408/440/64/64/638912711745820513.png) | **Arcana Novum** | Minecraft's biggest server-side magic mod: powerful items, multiblock structures, custom bosses and deep lore. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/ArcanaNovum) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/arcana-novum) |
| ![Ancestral Archetypes](https://media.forgecdn.net/avatars/thumbnails/1408/450/64/64/638912717043980891.png) | **Ancestral Archetypes** | A highly configurable, Origins-style mod that lets players pick a mob to gain unique abilities! | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/AncestralArchetypes) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/ancestral-archetypes) |
| ![Fabric Mail](https://media.forgecdn.net/avatars/thumbnails/1408/452/64/64/638912722073531988.png) | **Fabric Mail** | An in-game virtual mailbox system for sending packages and messages between online and offline players. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/fabric-mail/) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/fabric-mail) |
| ![Fabric Trade](https://media.forgecdn.net/avatars/thumbnails/1408/454/64/64/638912725376402999.png) | **Fabric Trade** | Adds /trade, a secure player-to-player trading interface. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/fabric-trade/) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/fabric-trade) |
| ![Limited AFK](https://media.forgecdn.net/avatars/thumbnails/1408/458/64/64/638912727134752343.png) | **Limited AFK** | AFK detection and management with configurable kick thresholds for servers. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/LimitedAFK/) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/limited-afk) |
| ![Links in Chat](https://media.forgecdn.net/avatars/thumbnails/1408/459/64/64/638912728833894506.png) | **Links in Chat** | Makes URLs posted in chat clickable. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/fabric-linksinchat/) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/links-in-chat) |
| ![PulseNet](https://media.forgecdn.net/avatars/thumbnails/1869/980/64/64/639172576844358822.png) | **PulseNet** | A networking optimization mod that uses packet batching and other optimizations. Fully compatible with Krypton. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/Pulse-MC/PulseNet) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/pulsenet) |

## Support

Questions go to the [Discord](https://discord.gg/dTKPeNEg6r), and bug reports and suggestions go to [GitHub Issues](https://github.com/borisshoes/EnderNexus/issues).

## Support My Work

Ender Nexus and all of my other mods are free and will stay that way. I make them in my spare time, so if they have been useful to you or your server and you would like to help keep development going, you can chip in at [borisshoes.net/donate](https://borisshoes.net/donate). Supporters get access to special skins in [Arcana Novum](https://www.curseforge.com/minecraft/mc-mods/arcana-novum), along with a special role and channel on the [Discord](https://discord.gg/dTKPeNEg6r). Every bit is always appreciated.

### License Notice

By using this project in any form, you hereby give your "express assent" for the terms of the license of this project, and acknowledge that I, BorisShoes, have fulfilled my obligation under the license to "make a reasonable effort under the circumstances to obtain the express assent of recipients to the terms of this License."
