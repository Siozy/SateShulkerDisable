package siozy.start.sateshulkersdisable.commands;

import org.bukkit.command.CommandSender;
import org.novasparkle.lunaspring.API.commands.Invocation;
import org.novasparkle.lunaspring.API.commands.annotations.Check;
import org.novasparkle.lunaspring.API.commands.annotations.SubCommand;
import siozy.start.sateshulkersdisable.configs.Config;
import siozy.start.sateshulkersdisable.configs.StatusConfig;

@SubCommand(appliedCommand = "sateshulkersdisable", commandIdentifiers = "reload")
@Check(permissions = "#.reload", flags = {})
public class ReloadSubCommand implements Invocation {
    @Override
    public void invoke(CommandSender commandSender, String[] strings) {
        if (strings.length < 1) {
            Config.sendMessage(commandSender, "noArgs");
            return;
        }

        Config.reload();
        StatusConfig.reload();
        Config.sendMessage(commandSender, "reloaded");
    }
}
