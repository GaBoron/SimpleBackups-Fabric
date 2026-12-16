# Simple Backups Fabric

**English** · [Deutsch](README.de-DE.md) · [日本語](README.ja-JP.md) · [Português (Brasil)](README.pt-BR.md) · [Русский](README.ru-RU.md) · [Türkçe](README.tr-TR.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

<p align="center">
  <img src="assets/simplebackups/icon.png" alt="Simple Backups Fabric icon" width="160">
</p>

An unofficial, community-maintained Fabric port of
[SimpleBackups](https://github.com/ChaoticTrials/SimpleBackups). It preserves
the scheduled and on-demand world-backup behavior of the corresponding upstream
version while replacing Forge and NeoForge platform integration with Fabric.

[![Modrinth downloads](https://img.shields.io/modrinth/dt/O8REYcgj?logo=modrinth&label=Modrinth%20downloads)](https://modrinth.com/mod/simple-backups-for-fabric) [![Minecraft Versions](https://img.shields.io/badge/dynamic/json?url=https%3A%2F%2Fapi.modrinth.com%2Fv2%2Fproject%2FO8REYcgj&query=%24.game_versions&label=Minecraft&logo=minecraft&color=62B47A)](https://modrinth.com/mod/simple-backups-for-fabric/versions)

> [!IMPORTANT]
> This project is not an official Fabric release by the SimpleBackups authors.
> Please report Fabric-port issues in this repository rather than to upstream.

## Downloads

Choose the release that matches your Minecraft version. The table links to
GitHub JARs; use the Modrinth badge above to browse versions published there.

| Minecraft / port | Required Fabric mods | Java | Download |
| --- | --- | --- | --- |
| **26.4**<br>[SimpleBackups Fabric 26.4.0](https://github.com/GaBoron/SimpleBackups-Fabric/tree/fabric/26.4) | Fabric Loader ≥ 0.20.1<br>Fabric API ≥ 0.169.4+26.4<br>Forge Config API Port ≥ 26.4.2 | 25+ | [GitHub JAR](artifacts/26.4/simplebackups-fabric-26.4.0.jar) |
| **26.3**<br>[SimpleBackups Fabric 26.3.2](https://github.com/GaBoron/SimpleBackups-Fabric/tree/fabric/26.3) | Fabric Loader ≥ 0.19.5<br>Fabric API ≥ 0.161.0+26.3<br>Forge Config API Port ≥ 26.3.1 | 25+ | [GitHub JAR](artifacts/26.3/simplebackups-fabric-26.3.2.jar) |
| **26.2**<br>[SimpleBackups Fabric 26.2.4](https://github.com/GaBoron/SimpleBackups-Fabric/tree/fabric/26.2) | Fabric Loader ≥ 0.19.3<br>Fabric API ≥ 0.158.0+26.2<br>Forge Config API Port ≥ 26.2.1 | 25+ | [GitHub JAR](artifacts/26.2/simplebackups-fabric-26.2.4.jar) |
| **26.1–26.1.2**<br>[SimpleBackups Fabric 26.1.7](https://github.com/GaBoron/SimpleBackups-Fabric/tree/fabric/26.1) | Fabric Loader ≥ 0.19.3<br>Fabric API ≥ 0.149.1+26.1.2<br>Forge Config API Port ≥ 26.1.5 | 25+ | [GitHub JAR](artifacts/26.1/simplebackups-fabric-26.1.7.jar) |
| **1.21.11**<br>[SimpleBackups Fabric 21.11.6](https://github.com/GaBoron/SimpleBackups-Fabric/tree/fabric/1.21.x) | Fabric Loader ≥ 0.19.3<br>Fabric API ≥ 0.141.6+1.21.11<br>Forge Config API Port ≥ 21.11.1 | 21+ | [GitHub JAR](artifacts/1.21.11/simplebackups-fabric-21.11.6.jar) |
| **1.21.9–1.21.10**<br>[SimpleBackups Fabric 21.9.10](https://github.com/GaBoron/SimpleBackups-Fabric/tree/fabric/1.21.9) | Fabric Loader ≥ 0.19.3<br>Fabric API ≥ 0.134.1+1.21.9<br>Forge Config API Port ≥ 21.9.8 | 21+ | [GitHub JAR](artifacts/1.21.9/simplebackups-fabric-21.9.10.jar) |
| **1.21.6–1.21.8**<br>[SimpleBackups Fabric 21.6.13](https://github.com/GaBoron/SimpleBackups-Fabric/tree/fabric/1.21.6) | Fabric Loader ≥ 0.19.3<br>Fabric API ≥ 0.128.2+1.21.6<br>Forge Config API Port ≥ 21.6.4 | 21+ | [GitHub JAR](artifacts/1.21.6/simplebackups-fabric-21.6.13.jar) |
| **1.21.1**<br>[SimpleBackups Fabric 4.0.30](https://github.com/GaBoron/SimpleBackups-Fabric/tree/fabric/1.21.1) | Fabric Loader ≥ 0.19.3<br>Fabric API ≥ 0.116.15+1.21.1<br>Forge Config API Port ≥ 21.1.1 | 21+ | [GitHub JAR](artifacts/1.21.1/simplebackups-fabric-4.0.30.jar) |
| **1.20.1**<br>[SimpleBackups Fabric 3.1.25](https://github.com/GaBoron/SimpleBackups-Fabric/tree/fabric/1.20.x) | Fabric Loader ≥ 0.19.3<br>Fabric API ≥ 0.92.12+1.20.1<br>Forge Config API Port ≥ 8.0.0 | 17+ | [GitHub JAR](artifacts/1.20.1/simplebackups-fabric-3.1.25.jar) |
| **1.19.4**<br>[SimpleBackups Fabric 2.2.11](https://github.com/GaBoron/SimpleBackups-Fabric/tree/fabric/1.19.x) | Fabric Loader ≥ 0.19.3<br>Fabric API ≥ 0.87.2+1.19.4<br>Forge Config API Port ≥ 6.0.2 | 17+ | [GitHub JAR](artifacts/1.19.4/simplebackups-fabric-2.2.11.jar) |
| **1.19.2**<br>[SimpleBackups Fabric 2.1.15](https://github.com/GaBoron/SimpleBackups-Fabric/tree/fabric/1.19.2) | Fabric Loader ≥ 0.19.3<br>Fabric API ≥ 0.77.0+1.19.2<br>Forge Config API Port ≥ 4.2.11 | 17+ | [GitHub JAR](artifacts/1.19.2/simplebackups-fabric-2.1.15.jar) |
| **1.18.2**<br>[SimpleBackups Fabric 1.1.18](https://github.com/GaBoron/SimpleBackups-Fabric/tree/fabric/1.18.x) | Fabric Loader ≥ 0.19.3<br>Fabric API ≥ 0.77.0+1.18.2<br>Forge Config API Port ≥ 3.2.4 | 17+ | [GitHub JAR](artifacts/1.18.2/simplebackups-fabric-1.1.18.jar) |

## Installation

1. Install the Fabric Loader for the matching Minecraft version.
2. Install the matching versions of Fabric API and Forge Config API Port.
3. Place the SimpleBackups Fabric JAR and its dependencies in the `mods` folder.
4. Start the game or dedicated server once to generate the configuration files.

The required dependency versions are declared in each JAR's `fabric.mod.json`.
Fabric Loader will report a clear dependency error if a required mod is missing
or incompatible.

## Features

- Scheduled backups when a world is running
- Manual backups through the `/simplebackups backup start` command
- Full and incremental backups, plus differential backups from Minecraft 1.20.1 onward
- Existing SimpleBackups configuration names and directory layout
- Backup-chain merging and storage-limit handling
- Dedicated-server and integrated-server support
- Optional compatibility integrations isolated when their mods are absent

Archive formats and advanced options follow the corresponding upstream version.
For example, the 1.21.11 line retains its period-correct ZIP-only behavior,
while newer version lines include the compression formats supported by their
matching upstream source.

## Attribution and license

SimpleBackups was created by the upstream project and contributors. This Fabric
port retains the upstream Apache License 2.0 and attribution; see [LICENSE](LICENSE)
and [NOTICE](NOTICE).
