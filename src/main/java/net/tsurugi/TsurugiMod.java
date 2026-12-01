package net.tsurugi;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.tsurugi.net.Network;
import net.tsurugi.suit.SuitEvents;

@Mod(TsurugiMod.MOD_ID)
public class TsurugiMod {
    public static final String MOD_ID = "tsurugi";

    public TsurugiMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(bus);
        ModItems.ITEMS.register(bus);
        ModItems.TABS.register(bus);
        ModMenus.MENUS.register(bus);
        net.tsurugi.suit.ArmorCap.removeAttributeCaps();
        MinecraftForge.EVENT_BUS.register(new net.tsurugi.suit.ArmorCap());
        bus.addListener(this::commonSetup);
        MinecraftForge.EVENT_BUS.register(new SuitEvents());
        MinecraftForge.EVENT_BUS.register(new net.tsurugi.suit.CookedDrops());
        MinecraftForge.EVENT_BUS.register(new net.tsurugi.suit.VesselEvents());
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(Network::register);
    }
}
