package io.github.hsdhdxhhx.cropreplant;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class CropReplantCommand implements CommandExecutor, TabCompleter {

    private final CropReplantPlugin plugin;

    public CropReplantCommand(CropReplantPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sender.sendMessage(Component.text("Usage: /" + label + " <toggle|reload>", NamedTextColor.YELLOW));
            return true;
        }

        String sub = args[0].toLowerCase();
        switch (sub) {
            case "toggle" -> {
                if (!(sender instanceof Player player)) {
                    sender.sendMessage(Component.text("Only players can use this command.", NamedTextColor.RED));
                    return true;
                }
                if (!player.hasPermission("cropreplant.use")) {
                    sender.sendMessage(Component.text("You do not have permission to use this command.", NamedTextColor.RED));
                    return true;
                }
                boolean enabled = plugin.togglePlayer(player.getUniqueId());
                if (enabled) {
                    player.sendMessage(Component.text("CropReplant enabled.", NamedTextColor.GREEN));
                } else {
                    player.sendMessage(Component.text("CropReplant disabled.", NamedTextColor.YELLOW));
                }
                return true;
            }
            case "reload" -> {
                if (!sender.hasPermission("cropreplant.admin")) {
                    sender.sendMessage(Component.text("You do not have permission to use this command.", NamedTextColor.RED));
                    return true;
                }
                plugin.loadSettings();
                sender.sendMessage(Component.text("CropReplant configuration reloaded.", NamedTextColor.GREEN));
                return true;
            }
            default -> {
                sender.sendMessage(Component.text("Usage: /" + label + " <toggle|reload>", NamedTextColor.YELLOW));
                return true;
            }
        }
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length != 1) {
            return Collections.emptyList();
        }

        String prefix = args[0].toLowerCase();
        List<String> completions = new ArrayList<>();

        if (sender instanceof Player && sender.hasPermission("cropreplant.use") && "toggle".startsWith(prefix)) {
            completions.add("toggle");
        }
        if (sender.hasPermission("cropreplant.admin") && "reload".startsWith(prefix)) {
            completions.add("reload");
        }

        return completions;
    }
}
