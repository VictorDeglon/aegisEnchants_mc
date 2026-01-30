package com.victordeglon.aegisenchants;

import org.bukkit.plugin.java.JavaPlugin;

public class AegisEnchants extends JavaPlugin {
    private static AegisEnchants instance;
    private ConfigManager cfg;
    private EnchantManager enchManager;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        cfg = new ConfigManager(this);
        enchManager = new EnchantManager(cfg);

        getCommand("ascench").setExecutor(new com.victordeglon.aegisenchants.commands.AscEnchCommand(this, cfg, enchManager));

        getServer().getPluginManager().registerEvents(new com.victordeglon.aegisenchants.listeners.DamageListener(cfg, enchManager), this);
        getServer().getPluginManager().registerEvents(new com.victordeglon.aegisenchants.listeners.ForgeListener(this, cfg, enchManager), this);
        getServer().getPluginManager().registerEvents(new com.victordeglon.aegisenchants.listeners.InventoryValidateListener(cfg, enchManager), this);

        getLogger().info("AegisEnchants enabled");
    }

    @Override
    public void onDisable() {
        getLogger().info("AegisEnchants disabled");
    }

    public static AegisEnchants getInstance() {return instance;}
    public ConfigManager getCfg() {return cfg;}
    public EnchantManager getEnchantManager() {return enchManager;}
}
