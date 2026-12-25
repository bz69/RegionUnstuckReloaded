package org.bz69.regionUnstuckReloaded;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ReloadCommand implements CommandExecutor, TabCompleter {

    private final RegionUnstuckReloaded plugin;
    private final UnstuckCommand unstuckCommand;

    /** Creates reload command handler. */
    public ReloadCommand(RegionUnstuckReloaded plugin, UnstuckCommand unstuckCommand) {
        this.plugin = plugin;
        this.unstuckCommand = unstuckCommand;
    }

    /** Handles /regionunstuck <unstuck|reload|exclude>. */
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        String usageRaw = plugin.getConfig().getString("messages.usage-reload", "§cUsage: /regionunstuck <unstuck|reload|exclude>");
        String usage = plugin.formatMessage(usageRaw);
        if (args.length == 0) {
            sender.sendMessage(usage);
            return true;
        }

        if ("unstuck".equalsIgnoreCase(args[0])) {
            return unstuckCommand.onCommand(sender, command, label, new String[0]);
        }

        if ("exclude".equalsIgnoreCase(args[0])) {
            if (!sender.hasPermission("regionunstuck.exclude") && !sender.hasPermission("regionunstuck.*")) {
                sender.sendMessage(plugin.formatMessage(
                    plugin.getConfig().getString("messages.no-permission", "§cNo permission.")
                ));
                return true;
            }

            if (args.length < 4) {
                sender.sendMessage(plugin.formatMessage(
                    plugin.getConfig().getString("messages.usage-exclude", "§cUsage: /regionunstuck exclude <add|remove> <world> <region>")
                ));
                return true;
            }

            String action = args[1];
            World world = Bukkit.getWorld(args[2]);
            if (world == null) {
                sender.sendMessage(plugin.formatMessage(
                    plugin.getConfig().getString("messages.exclude-world-not-found", "§cWorld not found.")
                ));
                return true;
            }

            String regionId = args[3];

            if ("add".equalsIgnoreCase(action)) {
                boolean added = plugin.addExcludedRegion(world.getName(), regionId);
                if (!added) {
                    sender.sendMessage(plugin.formatMessage(
                        plugin.getConfig().getString("messages.exclude-already", "§eRegion is already excluded.")
                    ));
                    return true;
                }

                sender.sendMessage(plugin.formatMessage(
                    plugin.getConfig().getString("messages.exclude-added", "§aRegion excluded.")
                ));
                return true;
            }

            if ("remove".equalsIgnoreCase(action)) {
                boolean removed = plugin.removeExcludedRegion(world.getName(), regionId);
                if (!removed) {
                    sender.sendMessage(plugin.formatMessage(
                        plugin.getConfig().getString("messages.exclude-not-found", "§eRegion is not excluded.")
                    ));
                    return true;
                }

                sender.sendMessage(plugin.formatMessage(
                    plugin.getConfig().getString("messages.exclude-removed", "§aRegion removed from exclusions.")
                ));
                return true;
            }

            sender.sendMessage(plugin.formatMessage(
                plugin.getConfig().getString("messages.usage-exclude", "§cUsage: /regionunstuck exclude <add|remove> <world> <region>")
            ));
            return true;
        }

        if (!"reload".equalsIgnoreCase(args[0])) {
            sender.sendMessage(usage);
            return true;
        }

        if (!sender.hasPermission("regionunstuck.reload") && !sender.hasPermission("regionunstuck.*")) {
            sender.sendMessage(plugin.formatMessage(
                plugin.getConfig().getString("messages.no-permission", "§cNo permission.")
            ));
            return true;
        }

        plugin.reloadConfig();
        plugin.reloadExclusions();
        plugin.registerAliases();
        sender.sendMessage(plugin.formatMessage(
            plugin.getConfig().getString("messages.config-reloaded", "§aConfiguration reloaded.")
        ));
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        boolean canExclude = sender.hasPermission("regionunstuck.exclude") || sender.hasPermission("regionunstuck.*");

        if (args.length == 1) {
            List<String> sub = new ArrayList<>();
            sub.add("unstuck");
            sub.add("reload");
            if (canExclude) {
                sub.add("exclude");
            }
            return sub;
        }
        if (args.length >= 2 && "exclude".equalsIgnoreCase(args[0]) && !canExclude) {
            return List.of();
        }
        if (args.length == 2 && "exclude".equalsIgnoreCase(args[0])) {
            return List.of("add", "remove");
        }
        if (args.length == 3 && "exclude".equalsIgnoreCase(args[0])) {
            String prefix = args[2].toLowerCase(Locale.ROOT);
            List<String> worlds = new ArrayList<>();
            for (World world : Bukkit.getWorlds()) {
                String name = world.getName();
                if (name.toLowerCase(Locale.ROOT).startsWith(prefix)) {
                    worlds.add(name);
                }
            }
            return worlds;
        }
        if (args.length == 4 && "exclude".equalsIgnoreCase(args[0]) && "remove".equalsIgnoreCase(args[1])) {
            String worldName = args[2];
            List<String> regions = plugin.getExcludedRegions(worldName);
            String prefix = args[3].toLowerCase(Locale.ROOT);
            List<String> result = new ArrayList<>();
            for (String r : regions) {
                if (r.toLowerCase(Locale.ROOT).startsWith(prefix)) {
                    result.add(r);
                }
            }
            return result;
        }
        return List.of();
    }
}
