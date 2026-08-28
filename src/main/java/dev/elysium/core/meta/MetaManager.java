package dev.elysium.core.meta;

import dev.elysium.core.ElysiumCore;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class MetaManager {

    private final ElysiumCore plugin;
    private File file;
    private FileConfiguration config;

    private String currentSeason;
    private final Map<String, Double> multipliers = new HashMap<>();

    public MetaManager(ElysiumCore plugin) {
        this.plugin = plugin;
        reload();
    }

    public void reload() {
        file = new File(plugin.getDataFolder(), "meta_rotation.yml");
        if (!file.exists()) {
            plugin.saveResource("meta_rotation.yml", false);
        }
        config = YamlConfiguration.loadConfiguration(file);
        
        currentSeason = config.getString("current-season", "&c&lMÙA 1");
        multipliers.clear();
        
        if (config.contains("multipliers")) {
            for (String key : config.getConfigurationSection("multipliers").getKeys(false)) {
                multipliers.put(key.toUpperCase(), config.getDouble("multipliers." + key, 1.0));
            }
        }
    }

    public String getCurrentSeason() {
        return currentSeason;
    }

    public double getMultiplier(String key) {
        if (key == null) return 1.0;
        return multipliers.getOrDefault(key.toUpperCase(), 1.0);
    }
    
    public Map<String, Double> getAllMultipliers() {
        return multipliers;
    }
}