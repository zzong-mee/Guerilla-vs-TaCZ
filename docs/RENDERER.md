# Rifleman renderer prototype

The client registers a humanoid renderer using the vanilla player mesh and an original 64x64 skin. The skin generator is deterministic and uses only Python standard library. Run python tools/generate_rifleman_texture.py to regenerate it.

The renderer source targets the modern render-state API, but Minecraft 26.3 compatibility has not been compiled or tested. Held-item rendering, TaCZ-specific pose animations, and custom geometry remain unverified or unimplemented.
