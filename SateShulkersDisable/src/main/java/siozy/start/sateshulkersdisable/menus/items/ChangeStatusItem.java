package siozy.start.sateshulkersdisable.menus.items;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.jetbrains.annotations.Range;
import org.novasparkle.lunaspring.API.menus.items.Item;
import siozy.start.sateshulkersdisable.configs.Config;
import siozy.start.sateshulkersdisable.configs.StatusConfig;

public class ChangeStatusItem extends Item {

    public ChangeStatusItem(ConfigurationSection section, @Range(from = 0L, to = 53L) int slot) {
        super(section, slot);
    }

    @Override
    public Item onClick(InventoryClickEvent e) {
        boolean isEnabled = StatusConfig.getStatus();
        e.setCancelled(true);
        Player player = (Player) e.getWhoClicked();
        if (!isEnabled) {
            Config.sendMessage(player, "enabled");
            isEnabled = true;
            StatusConfig.put(true);
        } else {
            Config.sendMessage(player, "disabled");
            isEnabled = false;
            StatusConfig.put(false);
        }
        return this;
    }
}
