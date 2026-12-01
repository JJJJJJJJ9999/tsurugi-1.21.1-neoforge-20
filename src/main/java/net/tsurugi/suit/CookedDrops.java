package net.tsurugi.suit;

import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.SimpleContainer;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;

/**
 * Animals that die to a bullet's flames drop their cooked food. Vanilla loot tables already do this for mobs that
 * die while burning; this covers modded animals whose loot tables don't, by smelting each food drop.
 */
public class CookedDrops {
    public static final String TAG = "tsurugi_ignited";

    @SubscribeEvent
    public void onDrops(LivingDropsEvent e) {
        if (!(e.getEntity() instanceof Animal animal) || !animal.getTags().contains(TAG)) return;
        var level = animal.level();
        for (ItemEntity drop : e.getDrops()) {
            ItemStack in = drop.getItem();
            if (in.isEmpty()) continue;
            level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, new SimpleContainer(in), level).ifPresent(r -> {
                ItemStack out = r.getResultItem(level.registryAccess());
                if (out.isEdible()) {
                    ItemStack cooked = out.copy();
                    cooked.setCount(in.getCount());
                    drop.setItem(cooked);
                }
            });
        }
    }
}
