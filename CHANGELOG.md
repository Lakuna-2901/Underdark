# Changelog

## 0.2.1-lakuna.1

- Ported Underdark 0.2.1 to Paper 1.21.1 (Java 21, api-version 1.21).
- ChunkGenerator/BlockPopulator rewritten to the modern WorldInfo/LimitedRegion API; SMOOTH_BRICK -> STONE_BRICKS, QUARTZ_ORE -> NETHER_QUARTZ_ORE; load: STARTUP added so the generator can be referenced from bukkit.yml.
- License text bundled into the jar.
