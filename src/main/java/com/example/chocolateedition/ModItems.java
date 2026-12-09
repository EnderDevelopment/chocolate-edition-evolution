package com.example.chocolateedition;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public final class ModItems {
    public static final Item CHOCOLATE_BAR = register("chocolate_bar", new Item.Properties());
    public static final Item DARK_CHOCOLATE_BAR = register("dark_chocolate_bar", new Item.Properties());
    public static final Item WHITE_CHOCOLATE_BAR = register("white_chocolate_bar", new Item.Properties());
    public static final Item HOT_CHOCOLATE = register("hot_chocolate", new Item.Properties());

    private ModItems() {
    }

    private static Item register(String name, Item.Properties properties) {
        ResourceKey<Item> key =
                ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ChocolateEditionMod.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ITEM, key, new Item(properties.setId(key)));
    }

    public static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(output -> {
            output.accept(CHOCOLATE_BAR);
            output.accept(DARK_CHOCOLATE_BAR);
            output.accept(WHITE_CHOCOLATE_BAR);
            output.accept(HOT_CHOCOLATE);
        });
    }
}
