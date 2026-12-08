package io.github.hsdhdxhhx.cropreplant;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public final class CropReplantPlugin extends JavaPlugin {

    private final Set<UUID> disabledPlayers = new HashSet<>();
    private final Set<String> disabledWorlds = new HashSet<>();

    private boolean requireHoe;
    private boolean autoPickup;
    private boolean playSound;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        loadSettings();

        getServer().getPluginManager().registerEvents(new CropListener(this), this);

        PluginCommand command = getCommand("cropreplant");
        if (command != null) {
            CropReplantCommand executor = new CropReplantCommand(this);
            command.setExecutor(executor);
            command.setTabCompleter(executor);
        }
    }

    public void loadSettings() {
        reloadConfig();
        requireHoe = getConfig().getBoolean("require-hoe", false);
        autoPickup = getConfig().getBoolean("auto-pickup", false);
        playSound = getConfig().getBoolean("play-sound", true);

        disabledWorlds.clear();
        List<String> worlds = getConfig().getStringList("disabled-worlds");
        for (String world : worlds) {
            if (world != null && !world.isBlank()) {
                disabledWorlds.add(world.toLowerCase());
            }
        }
    }

    public boolean isRequireHoe() {
        return requireHoe;
    }

    public boolean isAutoPickup() {
        return autoPickup;
    }

    public boolean isPlaySound() {
        return playSound;
    }

    public boolean isWorldDisabled(String worldName) {
        return disabledWorlds.contains(worldName.toLowerCase());
    }

    public boolean isDisabledForPlayer(UUID uuid) {
        return disabledPlayers.contains(uuid);
    }

    /**
     * Toggles crop replanting for a player.
     *
     * @param uuid player UUID
     * @return true if replanting is now enabled, false if now disabled
     */
    public boolean togglePlayer(UUID uuid) {
        if (disabledPlayers.contains(uuid)) {
            disabledPlayers.remove(uuid);
            return true;
        }
        disabledPlayers.add(uuid);
        return false;
    }
}
