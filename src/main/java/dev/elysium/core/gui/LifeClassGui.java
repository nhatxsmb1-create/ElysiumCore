package dev.elysium.core.gui;

import dev.elysium.core.ElysiumCore;
import dev.elysium.core.player.ClassManager;
import dev.elysium.core.player.ClassManager.ElysiumClass;
import dev.elysium.core.util.ColorUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class LifeClassGui implements Listener {
    private final ElysiumCore plugin;
    public static final String TITLE = ColorUtil.color("&8&lCHá»ŒN NGHá»€ NGHIá»†P");

    public LifeClassGui(ElysiumCore plugin) {
        this.plugin = plugin;
        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    public void open(Player p) {
        Inventory inv = Bukkit.createInventory(null, 27, TITLE);
        
        ItemStack bg = createItem(Material.BLACK_STAINED_GLASS_PANE, " ", "");
        for(int i=0; i<27; i++) inv.setItem(i, bg);

        ElysiumClass current = plugin.getClassManager().getPlayerClass(p);

        // Khai PhĂ¡ Giáº£
        inv.setItem(11, createClassItem(Material.DIAMOND_PICKAXE, ElysiumClass.FORGER, current));
        // LĂ£ng KhĂ¡ch
        inv.setItem(13, createClassItem(Material.COMPASS, ElysiumClass.FREELANCER, current));
        // Chiáº¿n Tháº§n
        inv.setItem(15, createClassItem(Material.DIAMOND_SWORD, ElysiumClass.STRIKER, current));

        p.openInventory(inv);
    }

    private ItemStack createClassItem(Material mat, ElysiumClass clazz, ElysiumClass currentClass) {
        boolean isCurrent = (clazz == currentClass);
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        
        meta.setDisplayName(ColorUtil.color(clazz.getColor() + "&l" + clazz.getDisplayName().toUpperCase()));
        List<String> lore = new ArrayList<>();
        lore.add("");
        
        if (clazz == ElysiumClass.FORGER) {
            lore.add(ColorUtil.color("&7* Nghá» chuyĂªn dá»¥ng cho ngÆ°á»i cĂ y má»."));
            lore.add(ColorUtil.color("&a+ 200% &7Tá»‘c Ä‘á»™ Ä‘Ă o má»"));
            lore.add(ColorUtil.color("&a+ Má»Ÿ khĂ³a 100% &7Tiá»m nÄƒng CĂºp Láº¯p RĂ¡p"));
            lore.add(ColorUtil.color("&c- 50% &7SĂ¡t thÆ°Æ¡ng chiáº¿n Ä‘áº¥u"));
        } else if (clazz == ElysiumClass.STRIKER) {
            lore.add(ColorUtil.color("&7* Nghá» chuyĂªn dá»¥ng Ä‘Ă¡nh Boss Ä‘i áº£i."));
            lore.add(ColorUtil.color("&a+ 150% &7SĂ¡t thÆ°Æ¡ng Ká»¹ nÄƒng VÅ© khĂ­"));
            lore.add(ColorUtil.color("&a+ Tá»‘i Æ°u hĂ³a 100% &7LĂµi Chiáº¿n Äáº¥u"));
            lore.add(ColorUtil.color("&c- 80% &7Tá»‘c Ä‘á»™ Ä‘Ă o má» (Bá»‹ pháº¿ CĂºp)"));
        } else if (clazz == ElysiumClass.FREELANCER) {
            lore.add(ColorUtil.color("&7* DĂ nh cho ngÆ°á»i chÆ¡i há»‡ CĂ y ÄÆ¡n Äá»™c (Solo)."));
            lore.add(ColorUtil.color("&e+ 100% &7SĂ¡t thÆ°Æ¡ng chiáº¿n Ä‘áº¥u (BĂ¬nh thÆ°á»ng)"));
            lore.add(ColorUtil.color("&e+ 100% &7Tá»‘c Ä‘á»™ Ä‘Ă o má» (BĂ¬nh thÆ°á»ng)"));
            lore.add(ColorUtil.color("&7KhĂ´ng cĂ³ buff Ä‘á»™t biáº¿n nĂ o."));
        }
        
        lore.add("");
        if (isCurrent) {
            lore.add(ColorUtil.color("&a&l[ ÄANG CHá»ŒN ]"));
            meta.addEnchant(org.bukkit.enchantments.Enchantment.RESPIRATION, 1, true);
            meta.addItemFlags(org.bukkit.inventory.ItemFlag.HIDE_ENCHANTS);
        } else {
            lore.add(ColorUtil.color("&eNháº¥p Ä‘á»ƒ chuyá»ƒn sang nghá» nĂ y."));
            if (currentClass != ElysiumClass.NONE) {
                lore.add(ColorUtil.color("&c(Tá»‘n phĂ­: 50,000 Báº¡c)")); // Tam thoi tru tien Bac de test
            }
        }
        
        meta.setLore(lore);
        item.setItemMeta(meta);
        return item;
    }
    
    private ItemStack createItem(Material mat, String name, String lore) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(ColorUtil.color(name));
        item.setItemMeta(meta);
        return item;
    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {
        if (!e.getView().getTitle().equals(TITLE)) return;
        e.setCancelled(true);
        
        Player p = (Player) e.getWhoClicked();
        ElysiumClass current = plugin.getClassManager().getPlayerClass(p);
        ElysiumClass target = null;
        
        if (e.getRawSlot() == 11) target = ElysiumClass.FORGER;
        else if (e.getRawSlot() == 13) target = ElysiumClass.FREELANCER;
        else if (e.getRawSlot() == 15) target = ElysiumClass.STRIKER;
        
        if (target != null && target != current) {
            // Tam thoi chua tich hop tru tien neu la chuyen doi tu nghe khac (Bo qua logic tru tien o day de test truoc)
            plugin.getClassManager().setPlayerClass(p, target);
            p.sendMessage(ColorUtil.color("&aBáº¡n Ä‘Ă£ chuyá»ƒn nghá» thĂ nh: " + target.getColor() + "&l" + target.getDisplayName()));
            p.closeInventory();
        }
    }
}