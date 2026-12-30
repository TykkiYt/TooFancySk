package me.tykki.toofancysk;

import ch.njol.skript.Skript;
import me.tykki.toofancysk.modules.HologramModule;
import me.tykki.toofancysk.modules.NpcModule;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.skriptlang.skript.addon.SkriptAddon;

import java.io.File;

public final class TooFancySk extends JavaPlugin {

    public static TooFancySk instance;
    private SkriptAddon addon;

    @Override
    public void onEnable() {
        instance = this;

        if (!Skript.isAcceptRegistrations()) {
            getLogger().severe("Skript is not accepting registrations! Disabling TooFancySk.");
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }

        addon = Skript.instance().registerAddon(getClass(), getName());
        addon.loadModules(
                new HologramModule(),
                new NpcModule()
        );

        getLogger().info("TooFancySk has been enabled!");

        // check for mineskin api key in FancyNpcs config
        Plugin fancyNpcs = Bukkit.getPluginManager().getPlugin("FancyNpcs");
        if (fancyNpcs == null) {
            getLogger().warning("FancyNpcs plugin not found! Skipping MineSkin API Key check.");
            return;
        }

        File fancyNpcsConfig = new File(fancyNpcs.getDataFolder(), "config.yml");
        if (!fancyNpcsConfig.exists()) {
            getLogger().warning("FancyNpcs config.yml not found! Please make sure FancyNpcs is installed correctly. (Or the server has started up for the first time)");
        } else {
            YamlConfiguration config = YamlConfiguration.loadConfiguration(fancyNpcsConfig);
            String apiKey = config.getString("mineskin_api_key");
            if (apiKey == null || apiKey.isEmpty()) {
                getLogger().warning("It is suggested to set your server's MineSkin API Key in the FancyNpcs config.yml to avoid rate limits.");
            } else {
                getLogger().info("FancyNpcs config.yml loaded successfully. MineSkin API Key is set.");
            }
        }
    }

    public TooFancySk getInstance() {
        return instance;
    }

    public SkriptAddon getAddon() {
        return addon;
    }

}
