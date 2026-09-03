package dev.elysium.core.command;

import dev.elysium.core.ElysiumCore;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class LifeClassCommand implements CommandExecutor {
    private final ElysiumCore plugin;

    public LifeClassCommand(ElysiumCore plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) return true;
        Player p = (Player) sender;
        plugin.getLifeClassGui().open(p);
        return true;
    }
}