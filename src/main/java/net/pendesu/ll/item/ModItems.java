package net.pendesu.ll.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.pendesu.ll.LibrariesLegends;

public class ModItems {

    public static final Item WAND = registerItem("wand");

    private static Item registerItem(String name) {
        Identifier id = Identifier.of(LibrariesLegends.MOD_ID, name);

        RegistryKey<Item> key = RegistryKey.of(
                RegistryKeys.ITEM,
                id
        );

        Item item = new Item(
                new Item.Settings().registryKey(key)
        );

        return Registry.register(
                Registries.ITEM,
                key,
                item
        );
    }

    public static void registerModItems() {
        LibrariesLegends.LOGGER.info(
                "Registering Mod Items for " + LibrariesLegends.MOD_ID
        );

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(WAND);
        });
    }
}