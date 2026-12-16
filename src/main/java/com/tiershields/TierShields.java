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
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.BlocksAttacks;

/**
 * Cuatro escudos nuevos. El comportamiento de bloqueo (angulo, delay, sonidos,
 * dano al item) replica el del escudo vanilla.
 *
 * Referencia de durabilidad: el escudo vanilla (336) hace de "escudo de hierro",
 * porque se fabrica con un lingote de hierro y es lo mas cercano que hay.
 *   piedra     = 1/3  de hierro  (112)  -> menos que cobre
 *   cobre      = 1/2  de hierro  (168)
 *   hierro     =       base      (336)
 *   diamante   = 1.5x hierro     (504)
 *   netherita  = 2x diamante     (1008)
 */
public class TierShields implements ModInitializer {
    public static final String MOD_ID = "tiershields";

    public static final int IRON_REFERENCE = 336;
    public static final int STONE_DURABILITY     = IRON_REFERENCE / 3;                 // 112
    public static final int COPPER_DURABILITY    = IRON_REFERENCE / 2;                 // 168
    public static final int DIAMOND_DURABILITY   = IRON_REFERENCE + IRON_REFERENCE / 2; // 504
    public static final int NETHERITE_DURABILITY = DIAMOND_DURABILITY * 2;             // 1008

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
        Item.Properties props = new Item.Properties().setId(key).durability(durability);
        props.component(DataComponents.BLOCKS_ATTACKS, vanillaShieldBlocking());
        props = extra.apply(props);
        return Registry.register(BuiltInRegistries.ITEM, key, new Item(props));
    }

    /**
     * Mismos valores que el escudo vanilla. Se construyen a mano porque los
     * componentes de Items.SHIELD aun no estan "bound" cuando el mod arranca
     * (de ahi el crash "Components not bound yet").
     */
    private static BlocksAttacks vanillaShieldBlocking() {
        return new BlocksAttacks(
                0.25F,   // segundos de delay antes de que el bloqueo funcione
                1.0F,    // escala del cooldown cuando un hacha lo desactiva
                List.of(new BlocksAttacks.DamageReduction(90.0F, Optional.empty(), 0.0F, 1.0F)),
                new BlocksAttacks.ItemDamageFunction(3.0F, 1.0F, 1.0F),
                Optional.of(DamageTypeTags.BYPASSES_SHIELD),
                Optional.of(SoundEvents.SHIELD_BLOCK),
                Optional.of(SoundEvents.SHIELD_BREAK));
    }
}
