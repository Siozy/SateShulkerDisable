package siozy.start.sateshulkersdisable.configs;

import org.novasparkle.lunaspring.API.configuration.Configuration;
import siozy.start.sateshulkersdisable.SateShulkersDisable;

public class StatusConfig {
    private static Configuration config;

    public static void init() {
        config = new Configuration(SateShulkersDisable.getInstance().getDataFolder(), "status");
    }

    public static void put(boolean value) {
        config.setBoolean("status", value);
        config.save();
    }

    public static String getString(String value) {
        return config.getString("statusStrings." + value);
    }

    public static boolean getStatus() {
        return config.getBoolean("status");
    }

    public static void reload() {
        config.reload(SateShulkersDisable.getInstance());
    }

}
