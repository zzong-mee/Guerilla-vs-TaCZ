# Development notes

## Environment

- Target: Minecraft 26.3 (Java 25), Fabric Loader >=0.19.5
- Gradle: use a 9.6+ installation compatible with Fabric Loom 1.17
- Suggested API baseline: Fabric API 0.161.0+26.3
- The TaCZ distribution inspected was `TACZ-Refabricated-26.3-1.1.8+fabric.26.3.R1-hotfix3.jar`.

### Local TaCZ JAR

If direct TaCZ Java API imports are needed later, copy the downloaded TaCZ mod locally to `libs/tacz-dev.jar`. This directory is ignored by Git. Never commit mod binaries without checking permissions and licenses. The current scaffold itself does not import TaCZ APIs, and its runtime dependency is expressed in fabric.mod.json.

### Checks

1. Configure JDK 25.
2. Run `gradle build`.
3. Launch Fabric client 26.3 with Fabric API, Forge Config API Port and TaCZ Refabricated.
4. Launch a dedicated server with the same dependencies.
5. Confirm the initialization log and that no classloading errors occur.
6. Only after the scaffold passes, implement one hostile entity, validate firing/reloading semantics, and test both singleplayer and multiplayer.

### Technical constraints

- Do not assume `IGunOperator` works on non-player entities: inspect and prototype it.
- Keep server-authoritative behavior for AI and damage. Avoid simulating combat only on the client.
- Use original names, models and textures. Do not copy the original Guerrilla vs Command assets.
- Avoid shipping the original TaCZ JAR as a shaded or nested dependency.
- Do not claim build success until Gradle and client/server tests actually succeed.
