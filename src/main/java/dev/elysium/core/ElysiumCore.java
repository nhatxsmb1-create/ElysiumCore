package dev.elysium.core;

import dev.elysium.core.achievement.AchievementManager;
import dev.elysium.core.command.LifeClassCommand;
import dev.elysium.core.command.MetaCommand;
import dev.elysium.core.config.ConfigManager;
import dev.elysium.core.database.DatabaseManager;
import dev.elysium.core.database.SQLiteDatabase;
import dev.elysium.core.gui.GuiManager;
import dev.elysium.core.gui.LifeClassGui;
import dev.elysium.core.gui.PlayerEditGui;
import dev.elysium.core.leaderboard.LeaderboardManager;
import dev.elysium.core.meta.MetaManager;
import dev.elysium.core.placeholder.ElysiumExpansion;
import dev.elysium.core.player.ClassManager;
import dev.elysium.core.player.PlayerManager;
import dev.elysium.core.season.SeasonManager;
import dev.elysium.core.util.CooldownManager;
import dev.elysium.core.util.Scheduler;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.RegisteredServiceProvider;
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
    private AchievementManager achievementManager;
    private Scheduler scheduler;
    private CooldownManager cooldownManager;
    private Economy econ = null;
    
    private GuiManager guiManager;
    private PlayerEditGui playerEditGui;
    private LifeClassGui lifeClassGui;

    @Override
    public void onEnable() {
        instance = this;
        
        if (!setupEconomy()) {
            getLogger().severe(String.format("[%s] - Disabled due to no Vault dependency found!", getDescription().getName()));
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        scheduler = new Scheduler(this);
        cooldownManager = new CooldownManager(this);
        configManager = new ConfigManager(this);
        
        // Instantiate SQLiteDatabase instead of DatabaseManager
        databaseManager = new SQLiteDatabase(this);
        databaseManager.connect();
        databaseManager.createTables();

        classManager = new ClassManager(this);
        playerManager = new PlayerManager(this);
        metaManager = new MetaManager(this);
        seasonManager = new SeasonManager(this);
        leaderboardManager = new LeaderboardManager(this);
        achievementManager = new AchievementManager(this);
        
        guiManager = new GuiManager(this);
        playerEditGui = new PlayerEditGui(this);
        lifeClassGui = new LifeClassGui(this);
        
        getCommand("elysiumcore").setExecutor(new ElysiumCommand(this));
        getCommand("emeta").setExecutor(new MetaCommand(this));
        getCommand("lifeclass").setExecutor(new LifeClassCommand(this));

        if (getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new ElysiumExpansion(this).register();
        }
        
        getServer().getPluginManager().registerEvents(guiManager, this);
        
        dev.elysium.core.api.CoreAPI.init(this);
    }
    
    @Override
    public void onDisable() {
        if (databaseManager != null) {
            databaseManager.disconnect();
        }
    }
    
    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }
        RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) {
            return false;
        }
        econ = rsp.getProvider();
        return econ != null;
    }
    
    public static ElysiumCore getInstance() { return instance; }
    public DatabaseManager getDatabaseManager() { return databaseManager; }
    public ConfigManager getConfigManager() { return configManager; }
    public PlayerManager getPlayerManager() { return playerManager; }
    public MetaManager getMetaManager() { return metaManager; }
    public SeasonManager getSeasonManager() { return seasonManager; }
    public LeaderboardManager getLeaderboardManager() { return leaderboardManager; }
    public ClassManager getClassManager() { return classManager; }
    public AchievementManager getAchievementManager() { return achievementManager; }
    public Scheduler getScheduler() { return scheduler; }
    public CooldownManager getCooldownManager() { return cooldownManager; }
    public Economy getEconomy() { return econ; }
    public GuiManager getGuiManager() { return guiManager; }
    public PlayerEditGui getPlayerEditGui() { return playerEditGui; }
    public LifeClassGui getLifeClassGui() { return lifeClassGui; }
}