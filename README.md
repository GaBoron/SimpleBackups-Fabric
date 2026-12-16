<!-- Modified by the Simple Backups Fabric project in 2026. Adapted from upstream SimpleBackups under Apache-2.0. -->
# Simple Backups Fabric

<p align="center">
  <img src="src/main/resources/assets/simplebackups/icon.png" alt="Simple Backups Fabric icon" width="160">
</p>

An unofficial, community-maintained Fabric port of
[SimpleBackups](https://github.com/ChaoticTrials/SimpleBackups), the scheduled
and on-demand Minecraft world backup mod created by the upstream authors.

This branch targets **Minecraft 1.21.9–1.21.10** and corresponds to upstream
**SimpleBackups 21.9.10**.

## Features

- Scheduled and manual full, incremental, and differential backups
- ZIP archives and backup-chain merging
- Existing TOML configuration names, keys, defaults, and directory layout
- Pause-state networking and client HUD
- Dedicated-server and integrated-server operation
- Optional Cherished Worlds and mc2discord integration, isolated when absent

Install Fabric Loader 0.19.3 or newer, Fabric API 0.134.1 or newer, and Forge Config API Port
21.9.8 or newer. Choose the files built for your Minecraft version.
Put the Simple Backups Fabric JAR in `mods/` and run `/simplebackups backup start`
to create a manual backup.

Full backups are enabled by default. The experimental backup system is
opt-in through `config/simplebackups-common-experimental.toml`.

Mod Menu is optional and exposes the configuration screen.

## Build

Minecraft 1.21.9–1.21.10 requires Java 21. The Gradle toolchain can download a matching
JDK automatically:

```powershell
.\gradlew.bat build
```

The release JAR is written to `build/libs/`.

## Attribution and license

This is not an official Fabric release by the upstream SimpleBackups project.
Original authorship and attribution are retained in [NOTICE](NOTICE). The
project remains licensed under the [Apache License 2.0](LICENSE).

Official upstream releases remain available on
[Modrinth](https://modrinth.com/mod/simple-backups) and
[CurseForge](https://www.curseforge.com/minecraft/mc-mods/simple-backups).
