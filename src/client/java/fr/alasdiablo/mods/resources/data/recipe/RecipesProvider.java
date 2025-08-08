package fr.alasdiablo.mods.resources.data.recipe;

import fr.alasdiablo.mods.resources.ExtendedResourcesRegistries;
import fr.alasdiablo.mods.resources.registry.ExtendedResourcesItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class RecipesProvider extends FabricRecipeProvider {
    public RecipesProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup registryLookup, RecipeExporter exporter) {
        return new RecipeGenerator(registryLookup, exporter) {
            @Override
            public void generate() {
                RegistryWrapper.Impl<Item> itemLookup = registries.getOrThrow(RegistryKeys.ITEM);
                this.offerReversibleCompactingRecipes(RecipeCategory.MISC, ExtendedResourcesItems.COAL_NUGGET, RecipeCategory.MISC, Items.COAL);
                this.offerReversibleCompactingRecipes(RecipeCategory.MISC, ExtendedResourcesItems.COPPER_NUGGET, RecipeCategory.MISC, Items.COPPER_INGOT);
                this.offerReversibleCompactingRecipes(RecipeCategory.MISC, ExtendedResourcesItems.DIAMOND_NUGGET, RecipeCategory.MISC, Items.DIAMOND);
                this.offerReversibleCompactingRecipes(RecipeCategory.MISC, ExtendedResourcesItems.EMERALD_NUGGET, RecipeCategory.MISC, Items.EMERALD);
                this.offerReversibleCompactingRecipes(RecipeCategory.MISC, ExtendedResourcesItems.LAPIS_NUGGET, RecipeCategory.MISC, Items.LAPIS_LAZULI);
                this.offerReversibleCompactingRecipes(RecipeCategory.MISC, ExtendedResourcesItems.REDSTONE_NUGGET, RecipeCategory.MISC, Items.REDSTONE);
                this.offerReversibleCompactingRecipes(RecipeCategory.MISC, ExtendedResourcesItems.NETHERITE_NUGGET, RecipeCategory.MISC, Items.NETHERITE_INGOT);

                this.offer2x2CompactingRecipe(RecipeCategory.MISC, Items.NETHERITE_SCRAP, ExtendedResourcesItems.NETHERITE_FRAGMENT);
                this.offerShapelessRecipe(ExtendedResourcesItems.NETHERITE_FRAGMENT, Items.NETHERITE_SCRAP, ExtendedResourcesRegistries.NETHERITE_FRAGMENT,4);

                this.offerSmelting(List.of(ExtendedResourcesItems.COPPER_DUST), RecipeCategory.MISC, Items.COPPER_INGOT, 0.7F, 200, "copper_ingot");
                this.offerSmelting(List.of(ExtendedResourcesItems.GOLD_DUST), RecipeCategory.MISC, Items.GOLD_INGOT, 1.0F, 200, "gold_ingot");
                this.offerSmelting(List.of(ExtendedResourcesItems.IRON_DUST), RecipeCategory.MISC, Items.IRON_INGOT, 0.7F, 200, "iron_ingot");

                this.offerBlasting(List.of(ExtendedResourcesItems.COPPER_DUST), RecipeCategory.MISC, Items.COPPER_INGOT, 0.7F, 100, "copper_ingot");
                this.offerBlasting(List.of(ExtendedResourcesItems.GOLD_DUST), RecipeCategory.MISC, Items.GOLD_INGOT, 1.0F, 100, "gold_ingot");
                this.offerBlasting(List.of(ExtendedResourcesItems.IRON_DUST), RecipeCategory.MISC, Items.IRON_INGOT, 0.7F, 100, "iron_ingot");
            }
        };
    }

    @Override
    public String getName() {
        return "Dio's Extended Resources - Recipe Provider";
    }
}
