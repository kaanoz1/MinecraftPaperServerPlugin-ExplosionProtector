package org.prag.mc.plugins.explosionProtector;

import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;
import org.prag.mc.plugins.explosionProtector.Config.ExplosionProtectorConfig;
import org.prag.mc.plugins.explosionProtector.Config.ExplosionProtectorConfigReader;
import org.prag.mc.plugins.explosionProtector.Constants.AnsiConstants;
import org.prag.mc.plugins.explosionProtector.Listeners.ExplosionListener;

public final class ExplosionProtector extends JavaPlugin {

    @Getter
    private ExplosionProtectorConfig explosionProtectorConfig;

    @Override
    public void onEnable() {
        try {
            ExplosionProtectorConfigReader reader = new ExplosionProtectorConfigReader(this);
            this.explosionProtectorConfig = reader.read();

            getServer().getPluginManager().registerEvents(new ExplosionListener(this), this);

            getServer().getConsoleSender().sendMessage(
                    AnsiConstants.CYAN + "[ExplosionProtector] " +
                            AnsiConstants.GREEN + "Configuration loaded successfully. System is active!" +
                            AnsiConstants.RESET
            );

        } catch (Exception e) {
            getLogger().severe(AnsiConstants.RED + "CRITICAL ERROR: Plugin could not be initialized!" + AnsiConstants.RESET);
            getLogger().severe(AnsiConstants.RED + "Reason: " + e.getMessage() + AnsiConstants.RESET);
            getServer().getPluginManager().disablePlugin(this);
            throw new RuntimeException("ExplosionProtector failed to start due to configuration error.", e);
        }
    }

    @Override
    public void onDisable() {
        getServer().getConsoleSender().sendMessage(
                AnsiConstants.YELLOW + "[ExplosionProtector] " +
                        AnsiConstants.RED + "Plugin disabled!" +
                        AnsiConstants.RESET
        );
    }

}