package siozy.start.sateshulkersdisable.commands;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.novasparkle.lunaspring.API.commands.Invocation;
import org.novasparkle.lunaspring.API.commands.annotations.Check;
import org.novasparkle.lunaspring.API.commands.annotations.ZeroArgSubCommand;
import org.novasparkle.lunaspring.API.commands.processor.ZeroArgCommand;
import org.novasparkle.lunaspring.API.menus.MenuManager;
import siozy.start.sateshulkersdisable.menus.MainMenu;

@ZeroArgSubCommand(value = "sateshulkersdisable")
@Check(permissions = "sateshulkersdisable.*", flags = {ZeroArgCommand.AccessFlag.PLAYER_ONLY})
public class ShulkerDisableCommand implements Invocation {
    @Override
    public void invoke(CommandSender commandSender, String[] strings) {
        Player player = (Player) commandSender;
        MenuManager.openInventory(new MainMenu(player));
    }
}
