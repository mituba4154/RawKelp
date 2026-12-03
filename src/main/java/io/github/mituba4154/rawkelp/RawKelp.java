// SPDX-License-Identifier: AGPL-3.0-only
package io.github.mituba4154.rawkelp;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.Consumable;
import io.papermc.paper.datacomponent.item.FoodProperties;
import io.papermc.paper.event.player.PlayerInventorySlotChangeEvent;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ItemSpawnEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.plugin.java.JavaPlugin;

public final class RawKelp extends JavaPlugin implements Listener {
    private FoodProperties rawFood;
    private FoodProperties driedFood;
    private Consumable rawConsumable;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        rawFood = readFood("raw-kelp", 1, 0.2f);
        driedFood = readFood("dried-kelp", 1, 0.6f);
        rawConsumable = Consumable.consumable().build();
        getServer().getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        PlayerInventory inventory = event.getPlayer().getInventory();
        for (int slot = 0; slot < inventory.getSize(); slot++) {
            updateSlot(inventory, slot);
        }
    }

    @EventHandler
    public void onSlotChange(PlayerInventorySlotChangeEvent event) {
        int slot = event.getSlot();
        if (!isKelp(event.getNewItemStack().getType()) || slot < 0
                || slot >= event.getPlayer().getInventory().getSize()) {
            return;
        }

        // 同期処理の途中でスロットを書き換えず、次の tick で現在のアイテムを確認する。
        var player = event.getPlayer();
        player.getScheduler().run(this, task -> updateSlot(player.getInventory(), slot), null);
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onItemSpawn(ItemSpawnEvent event) {
        ItemStack stack = event.getEntity().getItemStack();
        if (applyFood(stack)) {
            event.getEntity().setItemStack(stack);
        }
    }

    private void updateSlot(PlayerInventory inventory, int slot) {
        ItemStack stack = inventory.getItem(slot);
        if (stack != null && applyFood(stack)) {
            inventory.setItem(slot, stack);
        }
    }

    private boolean applyFood(ItemStack stack) {
        Material type = stack.getType();
        if (!isKelp(type)) {
            return false;
        }

        boolean raw = type == Material.KELP;
        FoodProperties target = raw ? rawFood : driedFood;
        FoodProperties current = stack.getData(DataComponentTypes.FOOD);
        boolean changed = current == null || current.nutrition() != target.nutrition()
                || current.saturation() != target.saturation() || current.canAlwaysEat();
        if (changed) {
            stack.setData(DataComponentTypes.FOOD, target);
        }
        if (raw && !stack.hasData(DataComponentTypes.CONSUMABLE)) {
            stack.setData(DataComponentTypes.CONSUMABLE, rawConsumable);
            return true;
        }
        return changed;
    }

    private static boolean isKelp(Material type) {
        return type == Material.KELP || type == Material.DRIED_KELP;
    }

    private FoodProperties readFood(String key, int defaultNutrition, float defaultSaturation) {
        FileConfiguration config = getConfig();
        double nutrition = config.getDouble(key + ".nutrition", Double.NaN);
        if (!Double.isFinite(nutrition) || nutrition < 0 || nutrition > 20
                || nutrition != Math.floor(nutrition)) {
            getLogger().warning(key + ".nutrition must be an integer from 0 to 20. Using " + defaultNutrition);
            nutrition = defaultNutrition;
        }

        double saturation = config.getDouble(key + ".saturation", Double.NaN);
        if (!Double.isFinite(saturation) || saturation < 0 || saturation > 20) {
            getLogger().warning(key + ".saturation must be a number from 0 to 20. Using " + defaultSaturation);
            saturation = defaultSaturation;
        }

        return FoodProperties.food()
                .nutrition((int) nutrition)
                .saturation((float) saturation)
                .canAlwaysEat(false)
                .build();
    }
}
