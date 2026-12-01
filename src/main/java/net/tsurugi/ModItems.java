package net.tsurugi;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.tsurugi.item.TsurugiArmorItem;
import net.tsurugi.item.TsurugiBladeItem;
import net.tsurugi.item.TsurugiBriefcaseItem;
import net.tsurugi.item.UnassignedBriefcaseItem;
import net.tsurugi.item.TsurugiMaterial;
import net.tsurugi.item.VesselItem;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TsurugiMod.MOD_ID);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TsurugiMod.MOD_ID);

    private static Item.Properties props() {
        return new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC);
    }

    /** Crafting component only. */
    public static final RegistryObject<Item> CORE =
            ITEMS.register("tsurugi_core", () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON)));
    /** The usable item: sensors + calls the mass-produced Tsurugi. */
    public static final RegistryObject<Item> BRIEFCASE =
            ITEMS.register("tsurugi_briefcase", () -> new TsurugiBriefcaseItem(props()));
    /** Craftable. Becomes the assigned briefcase when used on a vessel with a soul in it. */
    public static final RegistryObject<Item> BRIEFCASE_UNASSIGNED = ITEMS.register("tsurugi_briefcase_unassigned",
            () -> new UnassignedBriefcaseItem(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> BLADE =
            ITEMS.register("tsurugi_blade", () -> new TsurugiBladeItem(props()));
    public static final RegistryObject<Item> HELMET = ITEMS.register("tsurugi_helmet",
            () -> new TsurugiArmorItem(TsurugiMaterial.INSTANCE, ArmorItem.Type.HELMET, props()));
    public static final RegistryObject<Item> CHESTPLATE = ITEMS.register("tsurugi_chestplate",
            () -> new TsurugiArmorItem(TsurugiMaterial.INSTANCE, ArmorItem.Type.CHESTPLATE, props()));
    public static final RegistryObject<Item> LEGGINGS = ITEMS.register("tsurugi_leggings",
            () -> new TsurugiArmorItem(TsurugiMaterial.INSTANCE, ArmorItem.Type.LEGGINGS, props()));
    public static final RegistryObject<Item> BOOTS = ITEMS.register("tsurugi_boots",
            () -> new TsurugiArmorItem(TsurugiMaterial.INSTANCE, ArmorItem.Type.BOOTS, props()));

    /** Crafted from a core + a full iron armour set. Right-click a villager to arm it. */
    public static final RegistryObject<Item> VESSEL = ITEMS.register("tsurugi_vessel",
            () -> new VesselItem(ModBlocks.VESSEL.get(), new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON), false));
    /** The same vessel with a soul inside it. Place it and right-click with a briefcase. */
    public static final RegistryObject<Item> SOUL_VESSEL = ITEMS.register("tsurugi_vessel_soul",
            () -> new VesselItem(ModBlocks.VESSEL.get(), new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.RARE), true));

    public static final RegistryObject<CreativeModeTab> TAB = TABS.register("tsurugi",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.tsurugi"))
                    .icon(() -> new ItemStack(BRIEFCASE.get()))
                    .displayItems((params, out) -> {
                        out.accept(BRIEFCASE_UNASSIGNED.get());
                        out.accept(BRIEFCASE.get());
                        out.accept(CORE.get());
                        out.accept(VESSEL.get());
                        out.accept(SOUL_VESSEL.get());
                    })
                    .build());

    private ModItems() {}
}
