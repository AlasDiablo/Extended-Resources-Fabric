package fr.alasdiablo.mods.resources.data.lang;

import fr.alasdiablo.mods.resources.registry.ExtendedResourcesItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class LanguagesProvider {
    private static abstract class Global extends FabricLanguageProvider {
        protected Global(FabricDataOutput output, String locale, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
            super(output, locale, registryLookup);
        }
    }

    public static class English {
        private static class Common extends Global {
            protected Common(FabricDataOutput output, String locale, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, locale, registryLookup);
            }

            @Override
            public void generateTranslations(RegistryWrapper.WrapperLookup registryLookup, @NotNull TranslationBuilder translationBuilder) {
                translationBuilder.add(ExtendedResourcesItems.COAL_DUST, "Coal Dust");
                translationBuilder.add(ExtendedResourcesItems.COPPER_DUST, "Copper Dust");
                translationBuilder.add(ExtendedResourcesItems.DIAMOND_DUST, "Diamond Dust");
                translationBuilder.add(ExtendedResourcesItems.EMERALD_DUST, "Emerald Dust");
                translationBuilder.add(ExtendedResourcesItems.GOLD_DUST, "Gold Dust");
                translationBuilder.add(ExtendedResourcesItems.IRON_DUST, "Iron Dust");
                translationBuilder.add(ExtendedResourcesItems.LAPIS_DUST, "Lapis Dust");

                translationBuilder.add(ExtendedResourcesItems.COAL_NUGGET, "Coal Chunk");
                translationBuilder.add(ExtendedResourcesItems.COPPER_NUGGET, "Copper Nugget");
                translationBuilder.add(ExtendedResourcesItems.DIAMOND_NUGGET, "Diamond Shard");
                translationBuilder.add(ExtendedResourcesItems.EMERALD_NUGGET, "Emerald Shard");
                translationBuilder.add(ExtendedResourcesItems.LAPIS_NUGGET, "Lapis Lazuli Fragment");
                translationBuilder.add(ExtendedResourcesItems.REDSTONE_NUGGET, "Tiny Pile of Redstone");

                translationBuilder.add(ExtendedResourcesItems.NETHERITE_NUGGET, "Netherite Nugget");
                translationBuilder.add(ExtendedResourcesItems.NETHERITE_FRAGMENT, "Netherite Fragment");
            }
        }

        public static class UnitedKingdom extends Common {
            public UnitedKingdom(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, "en_gb", registryLookup);
            }
        }

        public static class UnitedStates extends Common {
            public UnitedStates(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, "en_us", registryLookup);
            }
        }

        public static class Canada extends Common {
            public Canada(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, "en_ca", registryLookup);
            }
        }

        public static class Australia extends Common {
            public Australia(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, "en_au", registryLookup);
            }
        }

        public static class NewZealand extends Common {
            public NewZealand(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, "en_nz", registryLookup);
            }
        }
    }

    public static class French {
        private static class Common extends Global {
            protected Common(FabricDataOutput output, String locale, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, locale, registryLookup);
            }

            @Override
            public void generateTranslations(RegistryWrapper.WrapperLookup registryLookup, @NotNull TranslationBuilder translationBuilder) {
                translationBuilder.add(ExtendedResourcesItems.COAL_DUST, "Poussière de charbon");
                translationBuilder.add(ExtendedResourcesItems.COPPER_DUST, "Poussière de cuivre");
                translationBuilder.add(ExtendedResourcesItems.DIAMOND_DUST, "Poussière de diamant");
                translationBuilder.add(ExtendedResourcesItems.EMERALD_DUST, "Poussière d'émeraude");
                translationBuilder.add(ExtendedResourcesItems.GOLD_DUST, "Poussière d'or");
                translationBuilder.add(ExtendedResourcesItems.IRON_DUST, "Poussière de fer");
                translationBuilder.add(ExtendedResourcesItems.LAPIS_DUST, "Poussière de lapis-lazuli");

                translationBuilder.add(ExtendedResourcesItems.COAL_NUGGET, "Morceau de charbon");
                translationBuilder.add(ExtendedResourcesItems.COPPER_NUGGET, "Pépite de cuivre");
                translationBuilder.add(ExtendedResourcesItems.DIAMOND_NUGGET, "Éclat de diamant");
                translationBuilder.add(ExtendedResourcesItems.EMERALD_NUGGET, "Éclat d'émeraude");
                translationBuilder.add(ExtendedResourcesItems.LAPIS_NUGGET, "Fragment de lapis-lazuli");
                translationBuilder.add(ExtendedResourcesItems.REDSTONE_NUGGET, "Petit tas de redstone");

                translationBuilder.add(ExtendedResourcesItems.NETHERITE_NUGGET, "Pépite de netherite");
                translationBuilder.add(ExtendedResourcesItems.NETHERITE_FRAGMENT, "Éclat de netherite");
            }
        }

        public static class France extends Common {
            public France(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, "fr_fr", registryLookup);
            }
        }

        public static class Canada extends Common {
            public Canada(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
                super(output, "fr_ca", registryLookup);
            }
        }
    }
}
