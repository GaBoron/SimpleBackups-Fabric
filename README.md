<!-- Modified by the Simple Backups Fabric project in 2026. Adapted from upstream SimpleBackups, Apache-2.0. -->
# Simple Backups Fabric

<p align="center">
  <img src="src/main/resources/assets/simplebackups/icon.png" alt="Simple Backups Fabric icon" width="160">
</p>

An unofficial, community-maintained Fabric port of [SimpleBackups](https://github.com/ChaoticTrials/SimpleBackups), the scheduled and on-demand Minecraft world backup mod created by the upstream authors.

This branch targets **Minecraft 1.18.2** and follows the upstream **1.18.x / 1.1.18** source line. It is ported directly from that version's source.

> [!IMPORTANT]
> This project is not an official Fabric release by the SimpleBackups authors. Please report Fabric-port issues in this repository.

## Features

- Scheduled and manual world backups through `/simplebackups backup start`
- Full and incremental ZIP backups, merging, filtering, retention, and storage limits
- Original SimpleBackups TOML configuration keys, defaults, and backup layout
- Pause-state client HUD and optional mc2discord integration

## Requirements

| Component | Required version |
| --- | --- |
| Minecraft | 1.18.2 |
| Fabric Loader | 0.19.3 or newer |
| Fabric API | 0.77.0+1.18.2 or newer compatible 1.18.2 build |
| Forge Config API Port | 3.2.4 or newer compatible 1.18.2 build |
| Java | 17 or newer |

Install Fabric API and Forge Config API Port alongside this mod.

## Build

Run Gradle with JDK 21 or newer. The toolchain targets Java 17.

```powershell
.\gradlew.bat build
```

## Credits and license

SimpleBackups is created by the [upstream authors](https://github.com/ChaoticTrials/SimpleBackups). This community port retains the Apache-2.0 license; see [LICENSE](LICENSE) and [NOTICE](NOTICE).
