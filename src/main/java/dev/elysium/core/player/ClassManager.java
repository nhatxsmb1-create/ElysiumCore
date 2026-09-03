package dev.elysium.core.player;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;
import dev.elysium.core.ElysiumCore;

public class ClassManager {
    private final ElysiumCore plugin;
    private final NamespacedKey classKey;

    public enum ElysiumClass {
        NONE("Vô Chức", "&7"),
        FORGER("Khai Phá Giả", "&e"),
        STRIKER("Chiến Thần", "&c"),
        FREELANCER("Lãng Khách", "&a");

        private final String displayName;
        private final String color;

        ElysiumClass(String displayName, String color) {
            this.displayName = displayName;
            this.color = color;
        }

        public String getDisplayName() { return displayName; }
        public String getColor() { return color; }
    }

    public ClassManager(ElysiumCore plugin) {
        this.plugin = plugin;
        this.classKey = new NamespacedKey(plugin, "player_class");
    }

    public ElysiumClass getPlayerClass(Player player) {
        if (player == null) return ElysiumClass.NONE;
        if (!player.getPersistentDataContainer().has(classKey, PersistentDataType.STRING)) {
            return ElysiumClass.NONE;
        }
        String className = player.getPersistentDataContainer().get(classKey, PersistentDataType.STRING);
        try {
            return ElysiumClass.valueOf(className);
        } catch (IllegalArgumentException e) {
            return ElysiumClass.NONE;
        }
    }

    public void setPlayerClass(Player player, ElysiumClass clazz) {
        if (player == null) return;
        player.getPersistentDataContainer().set(classKey, PersistentDataType.STRING, clazz.name());
    }
}