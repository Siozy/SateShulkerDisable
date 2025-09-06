package siozy.start.sateshulkersdisable.handlers;

import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryPickupItemEvent;
import org.bukkit.inventory.ItemStack;
import siozy.start.sateshulkersdisable.configs.StatusConfig;
import siozy.start.sateshulkersdisable.menus.items.ChangeStatusItem;

public class InvPickupHandler implements Listener {

    @EventHandler
    public void onInvPickup(InventoryPickupItemEvent e) {
        ItemStack item = e.getItem().getItemStack();

        if (StatusConfig.getStatus()) return;
        if (item.getType().name().contains("shulker")) e.setCancelled(true);

    }
}
