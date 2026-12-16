# Simple Backups Fabric

[English](README.md) · [Deutsch](README.de-DE.md) · [日本語](README.ja-JP.md) · [Português (Brasil)](README.pt-BR.md) · [Русский](README.ru-RU.md) · **Türkçe** · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

<p align="center">
  <img src="assets/simplebackups/icon.png" alt="Simple Backups Fabric icon" width="160">
</p>

[SimpleBackups](https://github.com/ChaoticTrials/SimpleBackups) modunun topluluk
tarafından sürdürülen, resmî olmayan Fabric portudur. İlgili upstream sürümünün
zamanlanmış ve elle başlatılan dünya yedekleme davranışını korurken Forge ve
NeoForge platform entegrasyonunu Fabric ile değiştirir.

[![Modrinth downloads](https://img.shields.io/modrinth/dt/O8REYcgj?logo=modrinth&label=Modrinth%20downloads)](https://modrinth.com/mod/simple-backups-for-fabric) [![Minecraft Versions](https://img.shields.io/badge/dynamic/json?url=https%3A%2F%2Fapi.modrinth.com%2Fv2%2Fproject%2FO8REYcgj&query=%24.game_versions&label=Minecraft&logo=minecraft&color=62B47A)](https://modrinth.com/mod/simple-backups-for-fabric/versions)

> [!IMPORTANT]
> Bu proje, SimpleBackups geliştiricilerinin resmî Fabric sürümü değildir.
> Fabric portuyla ilgili sorunları upstream projeye değil, bu depoya bildirin.

## İndirmeler

Minecraft sürümünüze uygun yayını seçin. Tabloda GitHub JAR bağlantıları bulunur; yukarıdaki Modrinth rozeti orada yayımlanan sürümlere götürür.

| Minecraft / Port | Gerekli Fabric modları | Java | İndirme |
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

## Kurulum

1. Minecraft sürümünüze uygun Fabric Loader'ı kurun.
2. Uygun Fabric API ve Forge Config API Port sürümlerini kurun.
3. SimpleBackups Fabric JAR dosyasını ve bağımlılıklarını `mods` klasörüne koyun.
4. Yapılandırma dosyalarının oluşturulması için oyunu veya özel sunucuyu bir kez başlatın.

Gerekli bağımlılık sürümleri her JAR içindeki `fabric.mod.json` dosyasında
belirtilir. Gerekli bir mod eksik veya uyumsuzsa Fabric Loader açık bir bağımlılık
hatası gösterir.

## Özellikler

- Dünya çalışırken zamanlanmış yedeklemeler
- `/simplebackups backup start` komutuyla elle yedekleme
- Tam ve artımlı yedeklemeler, Minecraft 1.20.1 ve sonrasında ayrıca diferansiyel yedeklemeler
- Mevcut SimpleBackups yapılandırma adları ve dizin yapısı
- Yedekleme zincirlerini birleştirme ve depolama sınırı yönetimi
- Özel ve tümleşik sunucu desteği
- İlgili modlar yokken güvenle yalıtılan isteğe bağlı uyumluluk entegrasyonları

Arşiv biçimleri ve gelişmiş seçenekler ilgili upstream sürümünü izler. Örneğin
1.21.11 dalı dönemine uygun yalnızca ZIP davranışını korurken, yeni sürüm dalları
eşleşen upstream kaynak kodunun desteklediği sıkıştırma biçimlerini içerir.

## Atıf ve lisans

SimpleBackups, upstream proje ve katkıda bulunanlar tarafından oluşturulmuştur.
Bu Fabric portu upstream Apache License 2.0 lisansını ve atıfları korur;
[LICENSE](LICENSE) ve [NOTICE](NOTICE) dosyalarına bakın.
