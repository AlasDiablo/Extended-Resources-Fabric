package fr.alasdiablo.mods.resources.registry;

import fr.alasdiablo.mods.lib.item.GroundCreativeModeTab;
import fr.alasdiablo.mods.resources.ExtendedResources;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ExtendedResourcesItemGroups {
    public static final RegistryKey<ItemGroup> EXTENDED_RESOURCES_ITEM_GROUP_KEY = RegistryKey.of(
            Registries.ITEM_GROUP.getKey(),
            Identifier.of(ExtendedResources.MOD_ID, "item_group")
    );

    public static final ItemGroup EXTENDED_RESOURCES_ITEM_GROUP = GroundCreativeModeTab.createBaseBuilder(FabricItemGroup.builder())
            .icon(() -> new ItemStack(ExtendedResourcesItems.DIAMOND_NUGGET))
            .displayName(Text.translatable("item_group." + ExtendedResources.MOD_ID + ".tab"))
            .build();

    public static void init() {
        Registry.register(Registries.ITEM_GROUP, EXTENDED_RESOURCES_ITEM_GROUP_KEY, EXTENDED_RESOURCES_ITEM_GROUP);
    }
}
