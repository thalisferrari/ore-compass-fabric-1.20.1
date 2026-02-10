package com.orecompass;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class Config {
    private static final Logger LOGGER = LoggerFactory.getLogger("ore_compass");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String CONFIG_FILE = "ore_compass.json";

    // Runtime values
    public static int basicRange = 16;
    public static int advancedRange = 32;
    public static int masterRange = 64;
    public static int updateInterval = 20;

    private static class ConfigData {
        int basicRange = 16;
        int advancedRange = 32;
        int masterRange = 64;
        int updateInterval = 20;
    }

    public static void load() {
        Path configPath = FabricLoader.getInstance().getConfigDir().resolve(CONFIG_FILE);

        if (Files.exists(configPath)) {
            try (Reader reader = Files.newBufferedReader(configPath)) {
                ConfigData data = GSON.fromJson(reader, ConfigData.class);
                if (data != null) {
                    basicRange = clamp(data.basicRange, 8, 64);
                    advancedRange = clamp(data.advancedRange, 16, 128);
                    masterRange = clamp(data.masterRange, 32, 256);
                    updateInterval = clamp(data.updateInterval, 5, 100);
                }
                LOGGER.info("Ore Compass config loaded.");
            } catch (IOException e) {
                LOGGER.error("Failed to load Ore Compass config, using defaults.", e);
            }
        } else {
            save();
            LOGGER.info("Ore Compass config created with defaults.");
        }
    }

    private static void save() {
        Path configPath = FabricLoader.getInstance().getConfigDir().resolve(CONFIG_FILE);

        ConfigData data = new ConfigData();
        data.basicRange = basicRange;
        data.advancedRange = advancedRange;
        data.masterRange = masterRange;
        data.updateInterval = updateInterval;

        try (Writer writer = Files.newBufferedWriter(configPath)) {
            GSON.toJson(data, writer);
        } catch (IOException e) {
            LOGGER.error("Failed to save Ore Compass config.", e);
        }
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
