package com.orecompass.client;

import com.orecompass.OreCompass;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;

public class OreCompassClient implements ClientModInitializer {

    public static final ResourceLocation ANGLE_PROPERTY = new ResourceLocation(OreCompass.MODID, "angle");

    @Override
    public void onInitializeClient() {
        // Register item property for compass needle rotation
        ItemProperties.register(
            OreCompass.BASIC_ORE_COMPASS,
            ANGLE_PROPERTY,
            new OreCompassPropertyFunction()
        );
        ItemProperties.register(
            OreCompass.ADVANCED_ORE_COMPASS,
            ANGLE_PROPERTY,
            new OreCompassPropertyFunction()
        );
        ItemProperties.register(
            OreCompass.MASTER_ORE_COMPASS,
            ANGLE_PROPERTY,
            new OreCompassPropertyFunction()
        );

        // Register HUD overlay
        HudRenderCallback.EVENT.register(OreCompassHudOverlay::render);
    }
}
