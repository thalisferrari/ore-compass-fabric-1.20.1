package com.orecompass;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.slf4j.Logger;

public class OreCompass implements ModInitializer {
    public static final String MODID = "ore_compass";
    private static final Logger LOGGER = LogUtils.getLogger();

    // Ore Compass Items
    public static final OreCompassItem BASIC_ORE_COMPASS = new OreCompassItem(1, new Item.Properties().stacksTo(1));
    public static final OreCompassItem ADVANCED_ORE_COMPASS = new OreCompassItem(2, new Item.Properties().stacksTo(1));
    public static final OreCompassItem MASTER_ORE_COMPASS = new OreCompassItem(3, new Item.Properties().stacksTo(1));

    // Recipe Serializer
    public static final RecipeSerializer<TuneCompassRecipe> TUNE_COMPASS_SERIALIZER = new TuneCompassRecipe.Serializer();

    // Creative Tab
    public static final CreativeModeTab ORE_COMPASS_TAB = FabricItemGroup.builder()
            .icon(() -> MASTER_ORE_COMPASS.getDefaultInstance())
            .title(Component.translatable("itemGroup.ore_compass.ore_compass_tab"))
            .displayItems((displayContext, entries) -> {
                entries.accept(BASIC_ORE_COMPASS);
                entries.accept(ADVANCED_ORE_COMPASS);
                entries.accept(MASTER_ORE_COMPASS);
            })
            .build();

    @Override
    public void onInitialize() {
        // Load config
        Config.load();

        // Register items
        Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(MODID, "basic_ore_compass"), BASIC_ORE_COMPASS);
        Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(MODID, "advanced_ore_compass"), ADVANCED_ORE_COMPASS);
        Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(MODID, "master_ore_compass"), MASTER_ORE_COMPASS);

        // Register recipe serializer
        Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, new ResourceLocation(MODID, "tune_compass"), TUNE_COMPASS_SERIALIZER);

        // Register creative tab
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, new ResourceLocation(MODID, "ore_compass_tab"), ORE_COMPASS_TAB);

        LOGGER.info("Ore Compass mod initialized!");
    }
}
