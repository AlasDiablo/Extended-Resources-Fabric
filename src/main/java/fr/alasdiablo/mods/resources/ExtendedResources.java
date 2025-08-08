package fr.alasdiablo.mods.resources;

import fr.alasdiablo.mods.resources.registry.ExtendedResourcesItemGroups;
import fr.alasdiablo.mods.resources.registry.ExtendedResourcesItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExtendedResources implements ModInitializer {
    public static final String MOD_ID = "dio_extended_resources";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Item Group");
        ExtendedResourcesItemGroups.init();

        LOGGER.info("Initializing Items");
        ExtendedResourcesItems.init();
    }
}
