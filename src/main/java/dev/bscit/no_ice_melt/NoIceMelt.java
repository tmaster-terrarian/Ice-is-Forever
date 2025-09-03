package dev.bscit.no_ice_melt;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(NoIceMelt.MOD_ID)
public class NoIceMelt
{
    public static final String MOD_ID = "no_ice_melt";
    private static final Logger LOGGER = LogUtils.getLogger();

    public static Boolean ENABLED = false;

    public NoIceMelt()
    {
        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);
        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, Config.SPEC);
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
        ENABLED = Config.enabled;
        if(!ENABLED)
        {
            LOGGER.info("Ice is Forever is disabled.");
            return;
        }

        LOGGER.info("Ice is Forever is enabled.");
    }
}
