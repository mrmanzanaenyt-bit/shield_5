package com.tiershields;

import java.util.List;
import java.util.Optional;
import java.util.function.UnaryOperator;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.component.BlocksAttacks;

public class TierShields implements ModInitializer {
    public static final String MOD_ID = "tiershields";

    public static final int IRON_REFERENCE = 336;
    public static final int STONE_DURABILITY     = IRON_REFERENCE / 3;
    public static final int COPPER_DURABILITY    = IRON_REFERENCE / 2;
    public static final int DIAMOND_DURABILITY   = IRON_REFERENCE + IRON_REFERENCE / 2;
    public static final int NETHERITE_DURABILITY = DIAMOND_DURABILITY * 2;

    public static final Item STONE_SHIELD     = register("stone_shield",     STONE_DURABILITY,     p -> p.repairable(ItemTags.STONE_TOOL_MATERIALS));
    public static final Item COPPER_SHIELD    = register("copper_shield",    COPPER_DURABILITY,    p -> p.repairable(Items.COPPER_INGOT));
    public static final Item DIAMOND_SHIELD   = register("diamond_shield",   DIAMOND_DURABILITY,   p -> p.repairable(Items.DIAMOND));
    public static final Item NETHERITE_SHIELD = register("netherite_shield", NETHERITE_DURABILITY, p -> p.repairable(Items.NETHERITE_INGOT));

    @Override
    public void onInitialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(output -> {
            output.accept(STONE_SHIELD);
            output.accept(COPPER_SHIELD);
            output.accept(DIAMOND_SHIELD);
            output.accept(NETHERITE_SHIELD);
        });
    }

    private static Item register(String name, int durability, UnaryOperator<Item.Properties> extra) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, name));
        Item.Properties props = new Item.Properties()
                .setId(key)
                .durability(durability)
                .equippableUnswappable(EquipmentSlot.OFFHAND)
                .delayedComponent(DataComponents.BLOCKS_ATTACKS, context -> new BlocksAttacks(
                        0.25F,
                        1.0F,
                        List.of(new BlocksAttacks.DamageReduction(90.0F, Optional.empty(), 0.0F, 1.0F)),
                        new BlocksAttacks.ItemDamageFunction(3.0F, 1.0F, 1.0F),
                        Optional.of(context.getOrThrow(DamageTypeTags.BYPASSES_SHIELD)),
                        Optional.of(SoundEvents.SHIELD_BLOCK),
                        Optional.of(SoundEvents.SHIELD_BREAK)))
                .component(DataComponents.BREAK_SOUND, SoundEvents.SHIELD_BREAK);
        props = extra.apply(props);
        return Registry.register(BuiltInRegistries.ITEM, key, new ShieldItem(props));
    }
}
