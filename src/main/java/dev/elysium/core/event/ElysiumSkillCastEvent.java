package dev.elysium.core.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class ElysiumSkillCastEvent extends Event {
    private static final HandlerList handlers = new HandlerList();
    
    private final Player player;
    private final String weaponId;
    private final String skillSlot;

    public ElysiumSkillCastEvent(Player player, String weaponId, String skillSlot) {
        this.player = player;
        this.weaponId = weaponId;
        this.skillSlot = skillSlot;
    }

    public Player getPlayer() {
        return player;
    }

    public String getWeaponId() {
        return weaponId;
    }
    
    public String getSkillSlot() {
        return skillSlot;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}