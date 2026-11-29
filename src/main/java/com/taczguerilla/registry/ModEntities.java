package com.taczguerilla.registry;

import com.taczguerilla.GuerillaVsTacz;
import com.taczguerilla.entity.GuerrillaRiflemanEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class ModEntities {
    private static final ResourceKey<EntityType<?>> KEY = ResourceKey.create(
        Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(GuerillaVsTacz.MOD_ID, "guerrilla_rifleman"));
    public static final EntityType<GuerrillaRiflemanEntity> RIFLEMAN = Registry.register(
        BuiltInRegistries.ENTITY_TYPE, KEY,
        EntityType.Builder.of(GuerrillaRiflemanEntity::new, MobCategory.MONSTER)
            .sized(0.6f, 1.95f).clientTrackingRange(8).build(KEY));

    public static void register() {
        FabricDefaultAttributeRegistry.register(RIFLEMAN, GuerrillaRiflemanEntity.createAttributes());
    }
}
