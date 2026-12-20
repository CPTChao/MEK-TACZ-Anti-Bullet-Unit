package com.splqmod.config;

import net.minecraftforge.common.ForgeConfigSpec;

public final class SpLQConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.LongValue ENERGY_PER_DAMAGE;
    public static final ForgeConfigSpec.BooleanValue ONLY_ARMOR_PIERCING;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.comment("Anti-Bullet Unit settings").push("anti_bullet_unit");
        ENERGY_PER_DAMAGE = builder
                .comment("Energy (FE) consumed per 1 point of damage absorbed.")
                .defineInRange("energyPerDamage", 50000L, 0L, Long.MAX_VALUE);
        ONLY_ARMOR_PIERCING = builder
                .comment("If true, only armor-piercing TACZ bullet damage (tacz:bullet_ignore_armor / tacz:bullet_void_ignore_armor) is absorbed.")
                .define("onlyArmorPiercing", false);
        builder.pop();
        SPEC = builder.build();
    }

    private SpLQConfig() {
    }
}
