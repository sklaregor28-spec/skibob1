package com.skebob;

import com.skebob.entity.SkebobEntity;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class SkebobMod implements ModInitializer {
    public static final String MOD_ID = "skebobmod";

    public static final EntityType<SkebobEntity> SKEBOB = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(MOD_ID, "skebob"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, SkebobEntity::new)
                    .dimensions(EntityDimensions.fixed(0.6f, 0.85f))
                    .build()
    );

    public static final Item SKEBOB_SPAWN_EGG = Registry.register(
            Registries.ITEM,
            new Identifier(MOD_ID, "skebob_spawn_egg"),
            new SpawnEggItem(SKEBOB, 0x17171C, 0x9E4D21, new FabricItemSettings())
    );

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(SKEBOB, SkebobEntity.createSkebobAttributes());
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(entries -> entries.add(SKEBOB_SPAWN_EGG));
    }
}
