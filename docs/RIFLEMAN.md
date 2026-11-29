# Rifleman prototype

Uncompiled development prototype. Entity registration, attributes, hostile targeting, navigation and TaCZ API adapter are implemented in source. The API signatures were inspected with javap from the supplied 26.3 R1-hotfix3 JAR.

The initial weapon is created on first attack; the NPC attempts TaCZ draw, aim, shoot, bolt and reload actions. Reload inventory support and actual NPC ammo behavior are not verified. No artificial damage fallback is used.

Before client testing, implement and register a compatible 26.3 renderer. Spawn egg, natural spawning, textures, ammunition supply, loot and faction filtering are not finished. Do not treat this as a playable release.

After compilation and renderer registration, test with /summon tacz_guerilla:guerrilla_rifleman in a disposable world. Check server logs, persistence, weapon behavior and multiplayer synchronization.

The local TaCZ JAR is required at libs/tacz-dev.jar for compilation. It is not committed.
