package siozy.start.sateshulkersdisable.menus;

import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.inventory.ItemStack;
import org.novasparkle.lunaspring.API.configuration.IConfig;
import org.novasparkle.lunaspring.API.menus.AMenu;
import org.novasparkle.lunaspring.API.menus.items.Item;
import siozy.start.sateshulkersdisable.configs.Config;
import siozy.start.sateshulkersdisable.configs.StatusConfig;
import siozy.start.sateshulkersdisable.menus.items.ChangeStatusItem;

public class MainMenu extends AMenu {
    private final ConfigurationSection statusChangeSection;

    public MainMenu(Player player) {
        super(player);
        this.initialize(Config.self(), true);
        this.statusChangeSection = Config.getSection("status");
    }

    @Override
    public void onOpen(InventoryOpenEvent inventoryOpenEvent) {
        ChangeStatusItem statusItem = new ChangeStatusItem(statusChangeSection,  statusChangeSection.getInt("slot"));
        String status = StatusConfig.getStatus() ? StatusConfig.getString("enabled") : StatusConfig.getString("disabled");
        statusItem.replaceLore(l -> l.replace("[status]", status));
        this.addItems(statusItem);

        this.insertAllItems();
    }

    @Override
    public void onClick(InventoryClickEvent inventoryClickEvent) {
        inventoryClickEvent.setCancelled(true);
        Item statusItem = this.findFirstItem(ChangeStatusItem.class);
        if (statusItem != null) {
            statusItem.onClick(inventoryClickEvent);
        }
    }

    @Override
    public void onClose(InventoryCloseEvent inventoryCloseEvent) {
        Config.sendMessage(inventoryCloseEvent.getPlayer(), "successEdit");
    }

    @Override
    public void onDrag(InventoryDragEvent inventoryDragEvent) {
        inventoryDragEvent.setCancelled(true);
    }
}
