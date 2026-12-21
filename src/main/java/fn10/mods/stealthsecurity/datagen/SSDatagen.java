package fn10.mods.stealthsecurity.datagen;

import fn10.mods.stealthsecurity.reg.SSBlocks;
import fn10.mods.stealthsecurity.reg.SSItems;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import static fn10.mods.stealthsecurity.StealthSecurity.MODID;

@EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
public class SSDatagen {

    public static boolean runningData = false;

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        runningData = true;
        event.createProvider(SSModelProvider::new);
        event.createProvider(SSLangProvider::new);
    }
}
