package fr.alasdiablo.mods.resources.data.tag;

import fr.alasdiablo.mods.resources.ExtendedResources;
import fr.alasdiablo.mods.resources.ExtendedResourcesRegistries;
import fr.alasdiablo.mods.resources.tag.ExtendedResourcesTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

import static fr.alasdiablo.mods.resources.ExtendedResourcesRegistries.*;
import static fr.alasdiablo.mods.resources.tag.ExtendedResourcesTags.Items.*;

public class ItemsTagsProvider extends FabricTagProvider<Item> {
    public ItemsTagsProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, RegistryKeys.ITEM, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {

        this.getTagBuilder(ExtendedResourcesTags.Items.DUSTS_COAL)
                .add(of(ExtendedResourcesRegistries.COAL_DUST))
                .build();

        this.getTagBuilder(DUSTS_COPPER).add(of(COPPER_DUST)).build();
        this.getTagBuilder(DUSTS_DIAMOND).add(of(DIAMOND_DUST)).build();
        this.getTagBuilder(DUSTS_EMERALD).add(of(EMERALD_DUST)).build();
        this.getTagBuilder(DUSTS_GOLD).add(of(GOLD_DUST)).build();
        this.getTagBuilder(DUSTS_IRON).add(of(IRON_DUST)).build();
        this.getTagBuilder(DUSTS_LAPIS).add(of(LAPIS_DUST)).build();

        this.getTagBuilder(DUSTS)
                .addTag(DUSTS_COAL.id())
                .addTag(DUSTS_COPPER.id())
                .addTag(DUSTS_DIAMOND.id())
                .addTag(DUSTS_EMERALD.id())
                .addTag(DUSTS_GOLD.id())
                .addTag(DUSTS_IRON.id())
                .addTag(DUSTS_LAPIS.id())
                .build();

        this.getTagBuilder(NUGGETS_COAL).add(of(COAL_NUGGET)).build();
        this.getTagBuilder(NUGGETS_COPPER).add(of(COPPER_NUGGET)).build();
        this.getTagBuilder(NUGGETS_DIAMOND).add(of(DIAMOND_NUGGET)).build();
        this.getTagBuilder(NUGGETS_EMERALD).add(of(EMERALD_NUGGET)).build();
        this.getTagBuilder(NUGGETS_LAPIS).add(of(LAPIS_NUGGET)).build();
        this.getTagBuilder(NUGGETS_REDSTONE).add(of(REDSTONE_NUGGET)).build();
        this.getTagBuilder(NUGGETS_NETHERITE).add(of(NETHERITE_NUGGET)).build();

        this.getTagBuilder(TINY_DUSTS_REDSTONE).add(of(REDSTONE_NUGGET)).build();
        this.getTagBuilder(TINY_DUSTS).addTag(TINY_DUSTS_REDSTONE.id()).build();

        this.getTagBuilder(NUGGETS)
                .addTag(NUGGETS_COAL.id())
                .addTag(NUGGETS_COPPER.id())
                .addTag(NUGGETS_DIAMOND.id())
                .addTag(NUGGETS_EMERALD.id())
                .addTag(NUGGETS_LAPIS.id())
                .addTag(NUGGETS_REDSTONE.id())
                .addTag(NUGGETS_NETHERITE.id())
                .build();
    }

    @Contract("_ -> new")
    private static @NotNull Identifier of(String name) {
        return Identifier.of(ExtendedResources.MOD_ID, name);
    }
}
