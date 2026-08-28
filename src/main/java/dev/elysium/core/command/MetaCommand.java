package dev.elysium.core.command;

import dev.elysium.core.ElysiumCore;
import dev.elysium.core.util.ColorUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

import java.util.Map;

public class MetaCommand implements CommandExecutor {

    private final ElysiumCore plugin;

    public MetaCommand(ElysiumCore plugin) {
        this.plugin = plugin;
    }

    private String translateKey(String key) {
        switch (key.toUpperCase()) {
            case "WARRIOR": return "Chiến Binh";
            case "MAGE": return "Pháp Sư";
            case "ASSASSIN": return "Sát Thủ";
            case "RANGER": return "Cung Thủ";
            case "BLOOD": return "Hệ Huyết";
            case "FROST": return "Hệ Băng";
            case "LIGHTNING": return "Hệ Lôi";
            default: return key;
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("reload") && sender.hasPermission("elysium.admin")) {
            plugin.getMetaManager().reload();
            sender.sendMessage(ColorUtil.color("&aĐã tải lại Meta Rotation!"));
            return true;
        }

        sender.sendMessage(ColorUtil.color("&8&m----------------------------------------"));
        sender.sendMessage(ColorUtil.color("         &6&lTỔNG QUAN META HIỆN TẠI"));
        sender.sendMessage(ColorUtil.color("  " + plugin.getMetaManager().getCurrentSeason()));
        sender.sendMessage("");
        
        Map<String, Double> map = plugin.getMetaManager().getAllMultipliers();
        for (Map.Entry<String, Double> entry : map.entrySet()) {
            double v = entry.getValue();
            String name = translateKey(entry.getKey());
            
            if (v > 1.0) {
                sender.sendMessage(ColorUtil.color("  &a▲ BUFF: &f" + name + " &7(+" + Math.round((v - 1.0)*100) + "% Sát thương)"));
            } else if (v < 1.0) {
                sender.sendMessage(ColorUtil.color("  &c▼ NERF: &f" + name + " &7(-" + Math.round((1.0 - v)*100) + "% Sát thương)"));
            } else {
                sender.sendMessage(ColorUtil.color("  &8▪ CÂN BẰNG: &f" + name + " &7(Giữ nguyên)"));
            }
        }
        
        sender.sendMessage(ColorUtil.color("&8&m----------------------------------------"));
        return true;
    }
}