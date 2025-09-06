package siozy.start.sateshulkersdisable;

import org.bukkit.plugin.java.JavaPlugin;
import org.novasparkle.lunaspring.API.commands.LunaExecutor;
import org.novasparkle.lunaspring.LunaPlugin;
import siozy.start.sateshulkersdisable.configs.Config;
import siozy.start.sateshulkersdisable.configs.StatusConfig;
import siozy.start.sateshulkersdisable.handlers.ClickHandler;
import siozy.start.sateshulkersdisable.handlers.InvPickupHandler;

public final class SateShulkersDisable extends LunaPlugin {
    private static SateShulkersDisable instance;

    @Override
    public void onEnable() {
        instance = this;

        super.onEnable();

        Config.init();
        StatusConfig.init();
        this.loadFile("status.yml");
        registerListeners(new ClickHandler(), new InvPickupHandler());

        LunaExecutor.initialize(this, "#.commands");


    }

    @Override
    public void onDisable() {
        super.onDisable();
        // Plugin shutdown logic
    }

    public static SateShulkersDisable getInstance() {
        return instance;
    }

}
