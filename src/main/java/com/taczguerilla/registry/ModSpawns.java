package com.taczguerilla.registry;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;

public final class ModSpawns {
    public static void register() {
        SpawnPlacements.register(ModEntities.RIFLEMAN, SpawnPlacementTypes.ON_GROUND,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
        BiomeModifications.addSpawn(context ->
            context.getBiomeKey().equals(Biomes.PLAINS)
            || context.getBiomeKey().equals(Biomes.FOREST)
            || context.getBiomeKey().equals(Biomes.DESERT)
            || context.getBiomeKey().equals(Biomes.SAVANNA),
            MobCategory.MONSTER, ModEntities.RIFLEMAN, 8, 1, 3);
    }
}
