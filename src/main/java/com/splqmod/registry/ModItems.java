package com.splqmod.registry;

import com.splqmod.SpLQMod;
import mekanism.api.gear.IModuleHelper;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, SpLQMod.MOD_ID);

    public static final RegistryObject<Item> ANTI_BULLET_UNIT = ITEMS.register(
            "anti_bullet_unit",
            () -> IModuleHelper.INSTANCE.createModuleItem(ModModules.ANTI_BULLET_UNIT, new Item.Properties())
    );

    private ModItems() {
    }
}
