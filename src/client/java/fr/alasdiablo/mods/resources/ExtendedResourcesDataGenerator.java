package fr.alasdiablo.mods.resources;

import fr.alasdiablo.mods.resources.data.lang.LanguagesProvider;
import fr.alasdiablo.mods.resources.data.model.ModelsProvider;
import fr.alasdiablo.mods.resources.data.recipe.RecipesProvider;
import fr.alasdiablo.mods.resources.data.tag.ItemsTagsProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExtendedResourcesDataGenerator implements DataGeneratorEntrypoint {
    public static final Logger LOGGER = LoggerFactory.getLogger(ExtendedResources.MOD_ID + "_data_generator");

    @Override
    public void onInitializeDataGenerator(@NotNull FabricDataGenerator fabricDataGenerator) {
        LOGGER.debug("Start data generator");
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        LOGGER.debug("Add Client Provider");

        LOGGER.debug("Add Block State and Block Model Provider");
        pack.addProvider(ModelsProvider::new);

        LOGGER.debug("Add Common Provider");

        LOGGER.debug("Add Language Provider");
        pack.addProvider(LanguagesProvider.French.Canada::new);
        pack.addProvider(LanguagesProvider.French.France::new);

        pack.addProvider(LanguagesProvider.English.Australia::new);
        pack.addProvider(LanguagesProvider.English.Canada::new);
        pack.addProvider(LanguagesProvider.English.NewZealand::new);
        pack.addProvider(LanguagesProvider.English.UnitedKingdom::new);
        pack.addProvider(LanguagesProvider.English.UnitedStates::new);

        LOGGER.debug("Start server data generator");

        LOGGER.debug("Add Tags Provider");
        pack.addProvider(ItemsTagsProvider::new);

        LOGGER.debug("Add Recipes Provider");
        pack.addProvider(RecipesProvider::new);
    }
}
