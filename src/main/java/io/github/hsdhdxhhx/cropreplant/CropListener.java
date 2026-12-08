package io.github.hsdhdxhhx.cropreplant;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.block.data.Ageable;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class CropListener implements Listener {

    private static final Map<Material, Material> CROP_SEEDS = new EnumMap<>(Material.class);
    private static final Set<Material> HOES = EnumSet.of(
            Material.WOODEN_HOE,
            Material.STONE_HOE,
            Material.IRON_HOE,
            Material.GOLDEN_HOE,
            Material.DIAMOND_HOE,
            Material.NETHERITE_HOE
    );

    static {
        CROP_SEEDS.put(Material.WHEAT, Material.WHEAT_SEEDS);
        CROP_SEEDS.put(Material.CARROTS, Material.CARROT);
        CROP_SEEDS.put(Material.POTATOES, Material.POTATO);
        CROP_SEEDS.put(Material.BEETROOTS, Material.BEETROOT_SEEDS);
        CROP_SEEDS.put(Material.NETHER_WART, Material.NETHER_WART);
        CROP_SEEDS.put(Material.COCOA, Material.COCOA_BEANS);
    }

    private final CropReplantPlugin plugin;

    public CropListener(CropReplantPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPlayerInteract(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }

        Block block = event.getClickedBlock();
        if (block == null) {
            return;
        }

        Material seedMaterial = CROP_SEEDS.get(block.getType());
        if (seedMaterial == null) {
            return;
        }

        if (!(block.getBlockData() instanceof Ageable ageable)) {
            return;
        }
        if (ageable.getAge() < ageable.getMaximumAge()) {
            return;
        }

        Player player = event.getPlayer();
        if (!player.hasPermission("cropreplant.use")) {
            return;
        }
        if (plugin.isDisabledForPlayer(player.getUniqueId())) {
            return;
        }
        if (plugin.isWorldDisabled(block.getWorld().getName())) {
            return;
        }

        ItemStack tool = player.getInventory().getItemInMainHand();
        if (plugin.isRequireHoe() && !HOES.contains(tool.getType())) {
            return;
        }

        BlockBreakEvent breakEvent = new BlockBreakEvent(block, player);
        breakEvent.setDropItems(false);
        Bukkit.getPluginManager().callEvent(breakEvent);
        if (breakEvent.isCancelled()) {
            return;
        }

        Collection<ItemStack> rawDrops = block.getDrops(tool, player);
        List<ItemStack> drops = new ArrayList<>(rawDrops.size());
        for (ItemStack item : rawDrops) {
            if (item != null && !item.getType().isAir() && item.getAmount() > 0) {
                drops.add(item.clone());
            }
        }

        boolean consumedSeed = false;
        Iterator<ItemStack> iterator = drops.iterator();
        while (iterator.hasNext()) {
            ItemStack drop = iterator.next();
            if (drop.getType() == seedMaterial) {
                if (drop.getAmount() <= 1) {
                    iterator.remove();
                } else {
                    drop.setAmount(drop.getAmount() - 1);
                }
                consumedSeed = true;
                break;
            }
        }

        if (!consumedSeed) {
            return;
        }

        event.setCancelled(true);

        ageable.setAge(0);
        block.setBlockData(ageable);

        Location dropLocation = block.getLocation().add(0.5, 0.5, 0.5);
        for (ItemStack drop : drops) {
            if (plugin.isAutoPickup()) {
                Map<Integer, ItemStack> leftover = player.getInventory().addItem(drop);
                for (ItemStack remaining : leftover.values()) {
                    block.getWorld().dropItemNaturally(dropLocation, remaining);
                }
            } else {
                block.getWorld().dropItemNaturally(dropLocation, drop);
            }
        }

        if (plugin.isPlaySound()) {
            Sound sound = block.getType() == Material.NETHER_WART
                    ? Sound.ITEM_NETHER_WART_PLANT
                    : Sound.ITEM_CROP_PLANT;
            block.getWorld().playSound(dropLocation, sound, 1.0f, 1.0f);
        }

        player.swingMainHand();
    }
}
