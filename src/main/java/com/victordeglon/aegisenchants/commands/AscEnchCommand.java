package com.victordeglon.aegisenchants.commands;

import com.victordeglon.aegisenchants.AegisEnchants;
import com.victordeglon.aegisenchants.ConfigManager;
import com.victordeglon.aegisenchants.EnchantManager;
import com.victordeglon.aegisenchants.util.AegisUtils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AscEnchCommand implements CommandExecutor, TabExecutor {
    private final AegisEnchants plugin;
    private final ConfigManager cfg;
    private final EnchantManager ench;

    public AscEnchCommand(AegisEnchants plugin, ConfigManager cfg, EnchantManager ench) {
        this.plugin = plugin; this.cfg = cfg; this.ench = ench;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) { sender.sendMessage("Usage: /ascench <reload|givebook|forge|debug|setAegis>"); return true; }
        switch (args[0].toLowerCase()) {
            case "reload":
                plugin.reloadConfig();
                sender.sendMessage("AegisEnchants config reloaded");
                return true;
            case "givebook":
                if (args.length < 4) { sender.sendMessage("Usage: /ascench givebook <player> <enchant> <level>"); return true; }
                Player p = Bukkit.getPlayer(args[1]);
                if (p == null) { sender.sendMessage("Player not found"); return true; }
                try {
                    String enchName = args[2].toUpperCase();
                    int lvl = Integer.parseInt(args[3]);
                    ItemStack book = AegisUtils.createEnchantBook(enchName, lvl);
                    p.getInventory().addItem(book);
                    sender.sendMessage("Gave book to " + p.getName());
                } catch (Exception ex) { sender.sendMessage("Error: " + ex.getMessage()); }
                return true;
            case "forge":
                if (!(sender instanceof Player)) { sender.sendMessage("In-game only"); return true; }
                Player pl = (Player) sender;
                // GUI placeholder
                pl.sendMessage("Opening Aegis forge GUI (placeholder)");
                return true;
            case "debug":
                if (args.length < 2) { sender.sendMessage("Usage: /ascench debug <player>"); return true; }
                Player dp = Bukkit.getPlayer(args[1]);
                if (dp == null) { sender.sendMessage("Player not found"); return true; }
                sender.sendMessage("Debug for " + dp.getName());
                sender.sendMessage("Aegis status: " + AegisUtils.getAegisTier(dp.getInventory().getHelmet()));
                return true;
            case "setaegis":
                if (args.length < 3) { sender.sendMessage("Usage: /ascench setAegis <player> <tier>"); return true; }
                Player tp = Bukkit.getPlayer(args[1]);
                if (tp == null) { sender.sendMessage("Player not found"); return true; }
                int tier = Integer.parseInt(args[2]);
                ItemStack helm = tp.getInventory().getHelmet();
                if (helm == null || helm.getType()==Material.AIR) { sender.sendMessage("Player has no helmet"); return true; }
                AegisUtils.setAegisTier(helm, tier);
                sender.sendMessage("Set Aegis tier on " + tp.getName());
                return true;
        }
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender commandSender, Command command, String s, String[] strings) {
        if (strings.length == 1) return List.of("reload","givebook","forge","debug","setAegis");
        return Collections.emptyList();
    }
}
