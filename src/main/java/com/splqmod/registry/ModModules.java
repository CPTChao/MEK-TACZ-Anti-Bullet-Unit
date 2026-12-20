package com.splqmod.registry;

import com.splqmod.SpLQMod;
import com.splqmod.module.ModuleAntiBulletUnit;
import mekanism.common.registration.impl.ModuleDeferredRegister;
import mekanism.common.registration.impl.ModuleRegistryObject;
import net.minecraft.world.item.Rarity;

public final class ModModules {
    public static final ModuleDeferredRegister MODULES = new ModuleDeferredRegister(SpLQMod.MOD_ID);

    public static final ModuleRegistryObject<ModuleAntiBulletUnit> ANTI_BULLET_UNIT = MODULES.register(
            "anti_bullet_unit",
            ModuleAntiBulletUnit::new,
            () -> ModItems.ANTI_BULLET_UNIT.get(),
            builder -> builder.rarity(Rarity.RARE).maxStackSize(1)
    );

    private ModModules() {
    }
}
