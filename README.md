# Guerilla vs TaCZ

A military warfare and guerrilla expansion mod for TaCZ Refabricated.

> **Status:** experimental scaffold (v0.1.0-alpha.1). No armed NPCs, structures, vehicles, or tested builds yet.

## Target environment

- Minecraft **26.3**
- Fabric Loader **0.19.5+**
- Java **25**
- Fabric API
- **TaCZ Refabricated** (mod ID `tacz`, specifically tested metadata of `1.1.8+fabric.26.3.R1-hotfix3`)
- Forge Config API Port **26.3.0+**, required by the selected TaCZ distribution.

This is a separately developed add-on. TaCZ itself is **not** bundled or redistributed.

## Current scope

Initial module entrypoint, mod metadata, Korean/English localization, and development setup. The first planned playable feature is a hostile guerrilla rifleman with server-authoritative behavior; its weapon integration must be prototyped against the real TaCZ APIs before it can be claimed functional.

See [ROADMAP.md](ROADMAP.md) and [docs/DEVELOPMENT.md](docs/DEVELOPMENT.md).

## Building

Use a JDK 25 installation and Gradle 9.6+ compatible with Loom 1.17. This repository deliberately does not check in TaCZ binaries. Refer to docs/DEVELOPMENT.md for optional local TaCZ development dependency and verified prerequisites.

```bash
gradle build
```

**Build has not yet been verified** in this repository. Do not distribute output as a tested mod until compilation and client/server launch checks pass.

## License

The license for original project code and assets has not yet been selected. No TaCZ source code, textures, models or JARs are included. Respect upstream and third-party licenses.
