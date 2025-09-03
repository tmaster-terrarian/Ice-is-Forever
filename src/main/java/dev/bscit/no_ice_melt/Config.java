package dev.bscit.no_ice_melt;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

@Mod.EventBusSubscriber(modid = NoIceMelt.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config
{
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    private static final ForgeConfigSpec.BooleanValue ENABLED = BUILDER
            .define("general.enabled", true);

    private static final ForgeConfigSpec.BooleanValue MELT_IN_OVERWORLD = BUILDER
            .define("conditions.meltInOverworld", false);

    private static final ForgeConfigSpec.BooleanValue MELT_IN_THE_NETHER = BUILDER
            .define("conditions.meltInTheNether", false);

    private static final ForgeConfigSpec.BooleanValue MELT_IN_THE_END = BUILDER
            .define("conditions.meltInTheEnd", false);

    private static final ForgeConfigSpec.BooleanValue MELT_IN_MODDED = BUILDER
            .define("conditions.meltInModded", false);

    static final ForgeConfigSpec SPEC = BUILDER.build();

    public static boolean enabled;
    public static boolean meltInOverworld;
    public static boolean meltInTheNether;
    public static boolean meltInTheEnd;
    public static boolean meltInModded;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event)
    {
        enabled = ENABLED.get();
        meltInOverworld = MELT_IN_OVERWORLD.get();
        meltInTheNether = MELT_IN_THE_NETHER.get();
        meltInTheEnd = MELT_IN_THE_END.get();
        meltInModded = MELT_IN_MODDED.get();
    }
}
