package com.splqmod.event;

import com.splqmod.registry.ModItems;
import com.splqmod.registry.ModModules;
import mekanism.api.MekanismIMC;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.fml.event.lifecycle.InterModEnqueueEvent;

public final class ModEvents {
    private ModEvents() {
    }

    public static void onInterModEnqueue(InterModEnqueueEvent event) {
        // Make the unit installable in all four MekaSuit pieces.
        MekanismIMC.addMekaSuitModules(ModModules.ANTI_BULLET_UNIT);
    }

    public static void onBuildCreativeTabContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(new ItemStack(ModItems.ANTI_BULLET_UNIT.get()));
        }
    }
}
