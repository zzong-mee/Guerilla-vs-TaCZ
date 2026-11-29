package com.taczguerilla.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public final class ModItems {
    private static final ResourceKey<Item> EGG_KEY = ResourceKey.create(Registries.ITEM,
        Identifier.fromNamespaceAndPath("tacz_guerilla", "guerrilla_rifleman_spawn_egg"));
    public static final Item RIFLEMAN_EGG = Registry.register(BuiltInRegistries.ITEM, EGG_KEY,
        new SpawnEggItem(new Item.Properties().setId(EGG_KEY).spawnEgg(ModEntities.RIFLEMAN)));

    public static void register() {
        // Registry initialization; creative tab integration awaits the 26.3 API.
        // The spawn egg remains available through /give.
    }
}
