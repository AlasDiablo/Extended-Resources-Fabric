package fr.alasdiablo.mods.resources.registry;

import fr.alasdiablo.mods.resources.ExtendedResources;
import fr.alasdiablo.mods.resources.ExtendedResourcesRegistries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.FuelRegistryEvents;
import net.minecraft.item.FuelRegistry;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;

public class ExtendedResourcesItems {
    public static final Item COAL_DUST    = register(ExtendedResourcesRegistries.COAL_DUST);
    public static final Item COPPER_DUST  = register(ExtendedResourcesRegistries.COPPER_DUST);
    public static final Item DIAMOND_DUST = register(ExtendedResourcesRegistries.DIAMOND_DUST);
    public static final Item EMERALD_DUST = register(ExtendedResourcesRegistries.EMERALD_DUST);
    public static final Item GOLD_DUST    = register(ExtendedResourcesRegistries.GOLD_DUST);
    public static final Item IRON_DUST    = register(ExtendedResourcesRegistries.IRON_DUST);
    public static final Item LAPIS_DUST   = register(ExtendedResourcesRegistries.LAPIS_DUST);

    public static final Item COAL_NUGGET     = register(ExtendedResourcesRegistries.COAL_NUGGET);
    public static final Item COPPER_NUGGET   = register(ExtendedResourcesRegistries.COPPER_NUGGET);
    public static final Item DIAMOND_NUGGET  = register(ExtendedResourcesRegistries.DIAMOND_NUGGET);
    public static final Item EMERALD_NUGGET  = register(ExtendedResourcesRegistries.EMERALD_NUGGET);
    public static final Item LAPIS_NUGGET    = register(ExtendedResourcesRegistries.LAPIS_NUGGET);
    public static final Item REDSTONE_NUGGET = register(ExtendedResourcesRegistries.REDSTONE_NUGGET);

    public static final Item NETHERITE_NUGGET   = register(ExtendedResourcesRegistries.NETHERITE_NUGGET);
    public static final Item NETHERITE_FRAGMENT = register(ExtendedResourcesRegistries.NETHERITE_FRAGMENT);

    public static @NotNull Item register(String name) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(ExtendedResources.MOD_ID, name));

        Item.Settings settings = new Item.Settings();
        Item item = new Item(settings.registryKey(itemKey));

        Registry.register(Registries.ITEM, itemKey, item);

        return item;
    }

    public static void init() {
        ItemGroupEvents.modifyEntriesEvent(ExtendedResourcesItemGroups.EXTENDED_RESOURCES_ITEM_GROUP_KEY).register((content) -> {
            content.add(COAL_DUST);
            content.add(COPPER_DUST);
            content.add(DIAMOND_DUST);
            content.add(EMERALD_DUST);
            content.add(GOLD_DUST);
            content.add(IRON_DUST);
            content.add(LAPIS_DUST);
            content.add(COAL_NUGGET);
            content.add(COPPER_NUGGET);
            content.add(DIAMOND_NUGGET);
            content.add(EMERALD_NUGGET);
            content.add(LAPIS_NUGGET);
            content.add(REDSTONE_NUGGET);
            content.add(NETHERITE_NUGGET);
            content.add(NETHERITE_FRAGMENT);
        });

        FuelRegistryEvents.BUILD.register((builder, context) -> {
            builder.add(COAL_DUST, 1600 / 9);
        });
    }
}
