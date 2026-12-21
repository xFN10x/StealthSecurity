package fn10.mods.stealthsecurity.client;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

import static fn10.mods.stealthsecurity.StealthSecurity.MODID;
import static fn10.mods.stealthsecurity.StealthSecurity.LOGGER;

@EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
public class CStealthSecurity {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        LOGGER.info("HELLO FROM CLIENT SETUP");
        LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }
}
