package siozy.start.sateshulkersdisable.configs;

import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.novasparkle.lunaspring.API.configuration.IConfig;
import siozy.start.sateshulkersdisable.SateShulkersDisable;

public class Config {
    private static IConfig config;

    public static FileConfiguration self() {
        return config.self();
    }

    public static void init() {
        SateShulkersDisable.getInstance().saveDefaultConfig();
        config = new IConfig(SateShulkersDisable.getInstance());
    }

    public static void reload() {
        config.reload(SateShulkersDisable.getInstance());
    }

    public static void sendMessage(CommandSender sender, String id, String...rpl) {
        config.sendMessage(sender, id, rpl);
    }

    public static int getInt(String path) {
        return config.getInt(path);
    }

    public static String getString(String path) {
        return config.getString(path);
    }

    public static ConfigurationSection getSection(String path) {
        return config.getSection(path);
    }

    public static boolean getBoolean(String path) {
        return config.getBoolean(path);
    }

    public static IConfig getConfig() {
        return config;
    }
}
