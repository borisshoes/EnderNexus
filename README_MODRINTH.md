<div align="center">

<img src="https://raw.githubusercontent.com/borisshoes/EnderNexus/main/src/main/resources/assets/endernexus/icon.png" alt="Ender Nexus" width="140">

# Ender Nexus

**Homes, warps, spawn, TPA and random teleports in one configurable mod.<br/>All Server-Sided; Players don't need any mods.**

[![Minecraft Version](https://img.shields.io/modrinth/game-versions/QfXOzeIK?style=for-the-badge&label=Minecraft&color=B13BDB)](https://modrinth.com/mod/ender-nexus/versions)
[![Server-side](https://img.shields.io/badge/Environment-Server--side-C65135?style=for-the-badge)](https://modrinth.com/mod/ender-nexus/versions)
[![Requires Fabric API](https://img.shields.io/badge/Requires-Fabric_API-DBD0B4?style=for-the-badge)](https://modrinth.com/mod/fabric-api)

[![Discord](https://img.shields.io/discord/1403978074550439966?style=for-the-badge&logo=discord&logoColor=white&label=Discord&color=5865F2)](https://discord.gg/dTKPeNEg6r)
[![Source](https://img.shields.io/badge/Source-GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/borisshoes/EnderNexus)
[![Donate](https://img.shields.io/badge/Support-Donate-EA4AAA?style=for-the-badge)](https://borisshoes.net/donate)

</div>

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

## Server Setup
Install Fabric Loader and [Fabric API](https://modrinth.com/mod/fabric-api) on your server, then put the Ender Nexus jar in the `mods` folder. Every other library is bundled, and players do not need to install anything. Every feature is on by default, and the settings are in `config/EnderNexus.properties` or in game with `/endernexus`.

## Need a Server?
[![RealisticNode Server Hosting](https://raw.githubusercontent.com/borisshoes/ArcanaNovum/main/non-mod-resources/realistic_node.png)](https://realisticnode.com/boris)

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
| <img src="https://cdn.modrinth.com/data/9J7sCd3t/e6ce366187de25be0efc7ecc736fc27f05452888_96.webp" alt="Arcana Novum" width="64"> | **Arcana Novum** | Minecraft's biggest server-side magic mod: powerful items, multiblock structures, custom bosses and deep lore. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/ArcanaNovum) [![Modrinth](https://img.shields.io/badge/Modrinth-00AF5C?logo=modrinth&logoColor=white)](https://modrinth.com/mod/arcana-novum) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/arcana-novum) |
| <img src="https://cdn.modrinth.com/data/xHHbHfVj/c6c224a3d8068cfb9b054e2a03eb9704906dd8cb_96.webp" alt="Ancestral Archetypes" width="64"> | **Ancestral Archetypes** | A highly configurable, Origins-style mod that lets players pick a mob to gain unique abilities! | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/AncestralArchetypes) [![Modrinth](https://img.shields.io/badge/Modrinth-00AF5C?logo=modrinth&logoColor=white)](https://modrinth.com/mod/ancestral-archetypes) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/ancestral-archetypes) |
| <img src="https://cdn.modrinth.com/data/Z63eULDV/dae01789d609498b8f1637ab31d8fe20b6108020_96.webp" alt="Fabric Mail" width="64"> | **Fabric Mail** | An in-game virtual mailbox system for sending packages and messages between online and offline players. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/fabric-mail/) [![Modrinth](https://img.shields.io/badge/Modrinth-00AF5C?logo=modrinth&logoColor=white)](https://modrinth.com/mod/fabric-mail) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/fabric-mail) |
| <img src="https://cdn.modrinth.com/data/u40ARaBc/028062616fc2fb729afdbdc697d60f93ff61a918_96.webp" alt="Fabric Trade" width="64"> | **Fabric Trade** | Adds /trade, a secure player-to-player trading interface. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/fabric-trade/) [![Modrinth](https://img.shields.io/badge/Modrinth-00AF5C?logo=modrinth&logoColor=white)](https://modrinth.com/mod/fabric-trade) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/fabric-trade) |
| <img src="https://cdn.modrinth.com/data/WdlqG9Gd/a401b9bf08c33d85c907025d6689c657b5168508_96.webp" alt="Limited AFK" width="64"> | **Limited AFK** | AFK detection and management with configurable kick thresholds for servers. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/LimitedAFK/) [![Modrinth](https://img.shields.io/badge/Modrinth-00AF5C?logo=modrinth&logoColor=white)](https://modrinth.com/mod/limited-afk) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/limited-afk) |
| <img src="https://cdn.modrinth.com/data/klpvLefw/97afbda2e56c3f14e04d0f9e0e1fe99db6bd2f27_96.webp" alt="Links in Chat" width="64"> | **Links in Chat** | Makes URLs posted in chat clickable. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/fabric-linksinchat/) [![Modrinth](https://img.shields.io/badge/Modrinth-00AF5C?logo=modrinth&logoColor=white)](https://modrinth.com/mod/links-in-chat) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/links-in-chat) |
| <img src="https://cdn.modrinth.com/data/C5TrjUEt/dc939ba47afafd637182bff0e566a80173d94c12_96.webp" alt="PulseNet" width="64"> | **PulseNet** | A networking optimization mod that uses packet batching and other optimizations. Fully compatible with Krypton. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/Pulse-MC/PulseNet) [![Modrinth](https://img.shields.io/badge/Modrinth-00AF5C?logo=modrinth&logoColor=white)](https://modrinth.com/mod/pulsenet) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/pulsenet) |

## Support
Questions go to the [Discord](https://discord.gg/dTKPeNEg6r), and bug reports and suggestions go to [GitHub Issues](https://github.com/borisshoes/EnderNexus/issues).

## Support My Work
Ender Nexus and all of my other mods are free and will stay that way. I make them in my spare time, so if they have been useful to you or your server and you would like to help keep development going, you can chip in at [borisshoes.net/donate](https://borisshoes.net/donate). Supporters get access to special skins in [Arcana Novum](https://modrinth.com/mod/arcana-novum), along with a special role and channel on the [Discord](https://discord.gg/dTKPeNEg6r). Every bit is always appreciated.

### License Notice
By using this project in any form, you hereby give your "express assent" for the terms of the license of this project, and acknowledge that I, BorisShoes, have fulfilled my obligation under the license to "make a reasonable effort under the circumstances to obtain the express assent of recipients to the terms of this License."
