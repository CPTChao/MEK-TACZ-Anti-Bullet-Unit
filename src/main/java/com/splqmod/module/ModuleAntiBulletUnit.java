package com.splqmod.module;

import com.splqmod.config.SpLQConfig;
import mekanism.api.gear.ICustomModule;
import mekanism.api.gear.IModule;
import mekanism.api.math.FloatingLong;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;

/**
 * MekaSuit module that uses suit energy to fully absorb TACZ bullet damage,
 * including armor-piercing rounds (tacz:bullet_ignore_armor / tacz:bullet_void_ignore_armor).
 *
 * Mekanism's CommonPlayerTickHandler#onEntityAttacked calls
 * ItemMekaSuitArmor#tryAbsorbAll for players. tryAbsorbAll queries
 * ICustomModule#getDamageAbsorbInfo for every enabled module installed in the
 * player's MekaSuit pieces. Returning a ModuleDamageAbsorbInfo with an
 * absorption ratio of 1.0 and an energy cost makes Mekanism fully absorb the
 * damage (deducting the energy cost from that MekaSuit piece) and cancel the
 * LivingAttackEvent.
 */
public class ModuleAntiBulletUnit implements ICustomModule<ModuleAntiBulletUnit> {
    /** Tag covering all TACZ bullet damage types: bullet, bullet_ignore_armor, bullet_void, bullet_void_ignore_armor. */
    public static final TagKey<DamageType> TACZ_BULLETS = TagKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("tacz", "bullets"));
    public static final ResourceKey<DamageType> TACZ_BULLET_IGNORE_ARMOR = ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("tacz", "bullet_ignore_armor"));
    public static final ResourceKey<DamageType> TACZ_BULLET_VOID_IGNORE_ARMOR = ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("tacz", "bullet_void_ignore_armor"));

    @Override
    public ModuleDamageAbsorbInfo getDamageAbsorbInfo(IModule<ModuleAntiBulletUnit> module, DamageSource source) {
        if (!isTaczBulletDamage(source)) {
            return null;
        }
        if (SpLQConfig.ONLY_ARMOR_PIERCING.get() && !isArmorPiercing(source)) {
            return null;
        }
        return new ModuleDamageAbsorbInfo(
                () -> 1.0F,
                () -> FloatingLong.create(SpLQConfig.ENERGY_PER_DAMAGE.get())
        );
    }

    public static boolean isTaczBulletDamage(DamageSource source) {
        return source.is(TACZ_BULLETS);
    }

    public static boolean isArmorPiercing(DamageSource source) {
        return source.typeHolder().is(TACZ_BULLET_IGNORE_ARMOR)
                || source.typeHolder().is(TACZ_BULLET_VOID_IGNORE_ARMOR);
    }
}
