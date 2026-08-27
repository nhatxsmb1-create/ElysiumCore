package dev.elysium.core.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class ElysiumUltimateEvent extends Event {
    private static final HandlerList handlers = new HandlerList();
    
    private final Player player;
    private final String weaponId;

    public ElysiumUltimateEvent(Player player, String weaponId) {
        this.player = player;
        this.weaponId = weaponId;
    }

    public Player getPlayer() {
        return player;
    }

    public String getWeaponId() {
        return weaponId;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}