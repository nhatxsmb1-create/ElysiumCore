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
    public static final String TITLE = ColorUtil.color("&8&lCHỌN NGHỀ NGHIỆP");

    public LifeClassGui(ElysiumCore plugin) {
        this.plugin = plugin;
        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    public void open(Player p) {
        Inventory inv = Bukkit.createInventory(null, 27, TITLE);
        
        ItemStack bg = createItem(Material.BLACK_STAINED_GLASS_PANE, " ", "");
        for(int i=0; i<27; i++) inv.setItem(i, bg);

        ElysiumClass current = plugin.getClassManager().getPlayerClass(p);

        // Khai Phá Giả
        inv.setItem(11, createClassItem(Material.DIAMOND_PICKAXE, ElysiumClass.FORGER, current));
        // Lãng Khách
        inv.setItem(13, createClassItem(Material.COMPASS, ElysiumClass.FREELANCER, current));
        // Chiến Thần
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
            lore.add(ColorUtil.color("&7* Nghề chuyên dụng cho người cày mỏ."));
            lore.add(ColorUtil.color("&a+ 200% &7Tốc độ đào mỏ"));
            lore.add(ColorUtil.color("&a+ Mở khóa 100% &7Tiềm năng Cúp Lắp Ráp"));
            lore.add(ColorUtil.color("&c- 50% &7Sát thương chiến đấu"));
        } else if (clazz == ElysiumClass.STRIKER) {
            lore.add(ColorUtil.color("&7* Nghề chuyên dụng đánh Boss đi ải."));
            lore.add(ColorUtil.color("&a+ 150% &7Sát thương Kỹ năng Vũ khí"));
            lore.add(ColorUtil.color("&a+ Tối ưu hóa 100% &7Lõi Chiến Đấu"));
            lore.add(ColorUtil.color("&c- 80% &7Tốc độ đào mỏ (Bị phế Cúp)"));
        } else if (clazz == ElysiumClass.FREELANCER) {
            lore.add(ColorUtil.color("&7* Dành cho người chơi hệ Cày Đơn Độc (Solo)."));
            lore.add(ColorUtil.color("&e+ 100% &7Sát thương chiến đấu (Bình thường)"));
            lore.add(ColorUtil.color("&e+ 100% &7Tốc độ đào mỏ (Bình thường)"));
            lore.add(ColorUtil.color("&7Không có buff đột biến nào."));
        }
        
        lore.add("");
        if (isCurrent) {
            lore.add(ColorUtil.color("&a&l[ ĐANG CHỌN ]"));
            meta.addEnchant(org.bukkit.enchantments.Enchantment.OXYGEN, 1, true);
            meta.addItemFlags(org.bukkit.inventory.ItemFlag.HIDE_ENCHANTS);
        } else {
            lore.add(ColorUtil.color("&eNhấp để chuyển sang nghề này."));
            if (currentClass != ElysiumClass.NONE) {
                lore.add(ColorUtil.color("&c(Tốn phí: 50,000 Bạc)")); // Tam thoi tru tien Bac de test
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
            p.sendMessage(ColorUtil.color("&aBạn đã chuyển nghề thành: " + target.getColor() + "&l" + target.getDisplayName()));
            p.closeInventory();
        }
    }
}