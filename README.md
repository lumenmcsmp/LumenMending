BetterThanMending 2.3.0
=========

![BetterThanMending](docs/thumbnail.png)

**Report issues to:** https://github.com/lumenmcsmp/BetterThanMending/issues
[![CurseForge](http://cf.way2muchnoise.eu/264738.svg)](https://www.curseforge.com/minecraft/mc-mods/better-than-mending) [![Modrinth Downloads](https://img.shields.io/modrinth/dt/better-than-mending?color=00AF5C&label=downloads&style=flat-square&logo=modrinth)](https://modrinth.com/mod/better-than-mending) [![Build status](https://github.com/legobmw99/BetterThanMending/actions/workflows/build.yml/badge.svg)](https://github.com/legobmw99/BetterThanMending/actions)

A simple mod to improve Mending: sneak + right-click an item with Mending to repair it, draining your XP.

**Recommends [LeivurUI](https://github.com/lumenmcsmp/LeivurUI)** (shared GUI library) on the client for the settings screen. Not needed on a server. To build from source, put `leivurui-<version>+26.3.jar` (built from the LeivurUI repo) in `libs/`.

## Fork changes (3.0.0, Fabric 26.3 only)
- Repairs up to **40 XP per click** (was 2, or 20 on the fast track) and, by default, spends only what the item needs, so one click can finish the job. Holding right-click keeps repeating.
- **Hold to finish (3.2.0):** while the button is held, each repeat doubles the XP of that click (40, 80, 160, ... up to `holdMaxXp`, 1000 by default), so a held right-click finishes a big repair in about half a second. Release for a pause and it starts again from the base amount. Options `holdRamp` and `holdMaxXp`.
- Config screen in **Mod Menu** (also `config/betterthanmending.json`): XP per click, keep-minimum XP, only-spend-needed, require-sneak.
- Config is read by whoever runs the logic: on a dedicated server edit the server's file.
- Forge/NeoForge modules removed in this fork.

Upstream: https://github.com/legobmw99/BetterThanMending (GPL-3.0)
