package com.victordeglon.aegisenchants;

import org.bukkit.enchantments.Enchantment;

public class EnchantManager {
    private final ConfigManager cfg;

    public EnchantManager(ConfigManager cfg) {
        this.cfg = cfg;
    }

    public double computeSharpnessExtraDamage(int level, boolean isPvP) {
        ConfigManager.EnchantConfig ec = cfg.getEnchantConfig("SHARPNESS");
        int vanilla = ec.vanillaCap;
        if (level <= vanilla) return 0;
        double base = computeByCurve(level, ec);
        double baseVanilla = computeByCurve(vanilla, ec);
        double extra = base - baseVanilla;
        double mul = isPvP ? ec.pvpMultiplier : ec.pveMultiplier;
        return extra * mul;
    }

    private double computeByCurve(int level, ConfigManager.EnchantConfig ec) {
        switch (ec.curve.toUpperCase()) {
            case "EXP":
                return Math.pow(level, 1.15);
            case "CUSTOM_TABLE":
                // Placeholder: simple linear fallback
                return level;
            case "LOG":
            default:
                return Math.log(level + 1) * 2.0;
        }
    }

    public double computeProtectionReductionFromExtra(int level, boolean isPvP) {
        ConfigManager.EnchantConfig ec = cfg.getEnchantConfig("PROTECTION");
        int vanilla = ec.vanillaCap;
        if (level <= vanilla) return 0;
        double base = computeByCurve(level, ec);
        double baseVanilla = computeByCurve(vanilla, ec);
        double extra = base - baseVanilla;
        double mul = isPvP ? ec.pvpMultiplier : ec.pveMultiplier;
        // Map into a fractional damage reduction (conservative)
        return Math.min(0.2, extra * 0.01 * mul);
    }

    public int getVanillaCap(Enchantment e) {
        try {
            String key = "";
            try {
                key = e.getKey().getKey();
            } catch (NoSuchMethodError | Exception ex) {
                try { key = e.getName(); } catch (Throwable t) { key = e.toString(); }
            }
            key = key.toLowerCase();
            if (key.contains("sharp")) return cfg.getEnchantConfig("SHARPNESS").vanillaCap;
            if (key.contains("protect")) return cfg.getEnchantConfig("PROTECTION").vanillaCap;
        } catch (Throwable ignored) {}
        return 0;
    }
}
