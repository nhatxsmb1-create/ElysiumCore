package dev.elysium.core;

import dev.elysium.core.command.LifeClassCommand;
import dev.elysium.core.command.MetaCommand;
import dev.elysium.core.config.ConfigManager;
import dev.elysium.core.database.DatabaseManager;
import dev.elysium.core.gui.LifeClassGui;
import dev.elysium.core.gui.PlayerEditGui;
import dev.elysium.core.leaderboard.LeaderboardManager;
import dev.elysium.core.meta.MetaManager;
import dev.elysium.core.placeholder.ElysiumExpansion;
import dev.elysium.core.player.ClassManager;
import dev.elysium.core.player.PlayerManager;
import dev.elysium.core.season.SeasonManager;
import org.bukkit.plugin.java.JavaPlugin;

public class ElysiumCore extends JavaPlugin {
    
    private static ElysiumCore instance;
    private DatabaseManager databaseManager;
    private ConfigManager configManager;
    private PlayerManager playerManager;
    private MetaManager metaManager;
    private SeasonManager seasonManager;
    private LeaderboardManager leaderboardManager;
    private ClassManager classManager;
    
    private PlayerEditGui playerEditGui;
    private LifeClassGui lifeClassGui;

    @Override
    public void onEnable() {
        instance = this;
        
        configManager = new ConfigManager(this);
        databaseManager = new DatabaseManager(this);
        classManager = new ClassManager(this);
        playerManager = new PlayerManager(this);
        metaManager = new MetaManager(this);
        seasonManager = new SeasonManager(this);
        leaderboardManager = new LeaderboardManager(this);
        
        playerEditGui = new PlayerEditGui(this);
        lifeClassGui = new LifeClassGui(this);
        
        getCommand("elysiumcore").setExecutor(new ElysiumCommand(this));
        getCommand("emeta").setExecutor(new MetaCommand(this));
        getCommand("lifeclass").setExecutor(new LifeClassCommand(this));

        if (getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new ElysiumExpansion(this).register();
        }
        
        getServer().getPluginManager().registerEvents(new dev.elysium.core.gui.GuiManager(), this);
    }
    
    @Override
    public void onDisable() {
        if (databaseManager != null) {
            databaseManager.disconnect();
        }
    }
    
    public static ElysiumCore getInstance() { return instance; }
    public DatabaseManager getDatabaseManager() { return databaseManager; }
    public ConfigManager getConfigManager() { return configManager; }
    public PlayerManager getPlayerManager() { return playerManager; }
    public MetaManager getMetaManager() { return metaManager; }
    public SeasonManager getSeasonManager() { return seasonManager; }
    public LeaderboardManager getLeaderboardManager() { return leaderboardManager; }
    public ClassManager getClassManager() { return classManager; }
    public PlayerEditGui getPlayerEditGui() { return playerEditGui; }
    public LifeClassGui getLifeClassGui() { return lifeClassGui; }
}