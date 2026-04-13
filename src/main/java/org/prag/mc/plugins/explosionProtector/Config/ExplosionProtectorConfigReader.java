package org.prag.mc.plugins.explosionProtector.Config;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.prag.mc.plugins.explosionProtector.Constants.AnsiConstants;
import org.prag.mc.plugins.explosionProtector.ExplosionProtector;

import java.io.File;
import java.io.IOException;

public class ExplosionProtectorConfigReader {
    private final ExplosionProtector plugin;

    public ExplosionProtectorConfigReader(ExplosionProtector plugin) {
        this.plugin = plugin;
    }

    public ExplosionProtectorConfig read() {
        if (!plugin.getDataFolder().exists()) {
            boolean created = plugin.getDataFolder().mkdirs();
            if (!created) {
                throw new RuntimeException(AnsiConstants.RED + "Could not create data folder!" + AnsiConstants.RESET);
            }
        }

        File configFile = new File(plugin.getDataFolder(), "config.yml");

        if (!configFile.exists()) {
            plugin.getLogger().info(AnsiConstants.YELLOW + "Config file not found, creating default..." + AnsiConstants.RESET);
            try {
                plugin.saveResource("config.yml", false);
            } catch (IllegalArgumentException e) {
                YamlConfiguration fallbackConfig = new YamlConfiguration();
                fallbackConfig.set("explosion.start-delay-seconds", 2.0);
                fallbackConfig.set("explosion.block-interval-seconds", 0.1);
                try {
                    fallbackConfig.save(configFile);
                } catch (IOException ioException) {
                    plugin.getLogger().severe(AnsiConstants.RED + "Failed to save fallback config!" + AnsiConstants.RESET);
                    throw new RuntimeException(ioException);
                }
            }
        }

        FileConfiguration config = YamlConfiguration.loadConfiguration(configFile);

        if (!config.contains("explosion.start-delay-seconds") || !config.contains("explosion.block-interval-seconds"))
            throw new RuntimeException(AnsiConstants.RED + "Invalid config structure! Missing required keys." + AnsiConstants.RESET);


        double startDelay = config.getDouble("explosion.start-delay-seconds");
        double interval = config.getDouble("explosion.block-interval-seconds");

        return new ExplosionProtectorConfig(startDelay, interval);
    }
}