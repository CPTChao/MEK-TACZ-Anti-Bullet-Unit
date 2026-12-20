package com.splqmod;

import com.splqmod.config.SpLQConfig;
import com.splqmod.event.ModEvents;
import com.splqmod.registry.ModItems;
import com.splqmod.registry.ModModules;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(SpLQMod.MOD_ID)
public class SpLQMod {
    public static final String MOD_ID = "splqmod";

    public SpLQMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modEventBus);
        ModModules.MODULES.register(modEventBus);
        modEventBus.addListener(ModEvents::onInterModEnqueue);
        modEventBus.addListener(ModEvents::onBuildCreativeTabContents);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, SpLQConfig.SPEC);
    }
}
