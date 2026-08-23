package dev.elysium.core.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class ElysiumDashEvent extends Event {
    private static final HandlerList handlers = new HandlerList();
    
    private final Player player;
    private final String weaponId;
    private final String skillId;

    public ElysiumDashEvent(Player player, String weaponId, String skillId) {
        this.player = player;
        this.weaponId = weaponId;
        this.skillId = skillId;
    }

    public Player getPlayer() {
        return player;
    }

    public String getWeaponId() {
        return weaponId;
    }
    
    public String getSkillId() {
        return skillId;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}