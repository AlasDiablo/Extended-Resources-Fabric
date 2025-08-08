package fr.alasdiablo.mods.resources.data.model;

import fr.alasdiablo.mods.resources.registry.ExtendedResourcesItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.BlockStateModelGenerator;
import net.minecraft.client.data.ItemModelGenerator;
import net.minecraft.client.data.Models;

public class ModelsProvider extends FabricModelProvider {
    public ModelsProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {

    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ExtendedResourcesItems.COAL_DUST, Models.GENERATED);
        itemModelGenerator.register(ExtendedResourcesItems.COPPER_DUST, Models.GENERATED);
        itemModelGenerator.register(ExtendedResourcesItems.DIAMOND_DUST, Models.GENERATED);
        itemModelGenerator.register(ExtendedResourcesItems.EMERALD_DUST, Models.GENERATED);
        itemModelGenerator.register(ExtendedResourcesItems.GOLD_DUST, Models.GENERATED);
        itemModelGenerator.register(ExtendedResourcesItems.IRON_DUST, Models.GENERATED);
        itemModelGenerator.register(ExtendedResourcesItems.LAPIS_DUST, Models.GENERATED);

        itemModelGenerator.register(ExtendedResourcesItems.COAL_NUGGET, Models.GENERATED);
        itemModelGenerator.register(ExtendedResourcesItems.COPPER_NUGGET, Models.GENERATED);
        itemModelGenerator.register(ExtendedResourcesItems.DIAMOND_NUGGET, Models.GENERATED);
        itemModelGenerator.register(ExtendedResourcesItems.EMERALD_NUGGET, Models.GENERATED);
        itemModelGenerator.register(ExtendedResourcesItems.LAPIS_NUGGET, Models.GENERATED);
        itemModelGenerator.register(ExtendedResourcesItems.REDSTONE_NUGGET, Models.GENERATED);

        itemModelGenerator.register(ExtendedResourcesItems.NETHERITE_NUGGET, Models.GENERATED);
        itemModelGenerator.register(ExtendedResourcesItems.NETHERITE_FRAGMENT, Models.GENERATED);
    }
}
