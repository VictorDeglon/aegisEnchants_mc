package com.victordeglon.aegisenchants;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Map;

public class ConfigManager {
    private final JavaPlugin plugin;
    private final FileConfiguration cfg;

    public ConfigManager(JavaPlugin plugin) {
        this.plugin = plugin;
        this.cfg = plugin.getConfig();
    }

    public FileConfiguration getConfig() { return cfg; }

    public EnchantConfig getEnchantConfig(String key) {
        ConfigurationSection s = cfg.getConfigurationSection("enchants." + key);
        if (s == null) return EnchantConfig.defaults();
        EnchantConfig ec = new EnchantConfig();
        ec.maxLevel = s.getInt("maxLevel", 10);
        ec.vanillaCap = s.getInt("vanillaCap", 5);
        ec.curve = s.getString("curve", "LOG");
        ec.pvpMultiplier = s.getDouble("pvpMultiplier", 1.0);
        ec.pveMultiplier = s.getDouble("pveMultiplier", 1.0);
        return ec;
    }

    public double getMaxCombinedPvpReduction() {
        return cfg.getDouble("protection.maxCombinedPvpReduction", 0.45);
    }

    public static class EnchantConfig {
        public int maxLevel;
        public int vanillaCap;
        public String curve;
        public double pvpMultiplier;
        public double pveMultiplier;

        public static EnchantConfig defaults() {
            EnchantConfig e = new EnchantConfig();
            e.maxLevel = 10; e.vanillaCap = 5; e.curve = "LOG"; e.pvpMultiplier = 1.0; e.pveMultiplier = 1.0; return e;
        }
    }
}
