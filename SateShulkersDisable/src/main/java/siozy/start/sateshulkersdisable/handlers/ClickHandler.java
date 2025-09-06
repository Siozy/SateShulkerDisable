package siozy.start.sateshulkersdisable.handlers;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import siozy.start.sateshulkersdisable.configs.Config;
import siozy.start.sateshulkersdisable.configs.StatusConfig;
import siozy.start.sateshulkersdisable.menus.items.ChangeStatusItem;

public class ClickHandler implements Listener {

    @EventHandler
    public void onClick(InventoryClickEvent e) {
        Player player = (Player) e.getWhoClicked();
        ItemStack item = e.getCurrentItem();

        if (StatusConfig.getStatus()) return;
        if (item == null || item.getType() == Material.AIR) return;

        if (item.getType().name().contains("shulker")) {
            e.setCancelled(true);
            Config.sendMessage(player, "cannotInsertShulker");
        }
    }
}
