package fn10.mods.stealthsecurity.datagen;

import fn10.mods.stealthsecurity.reg.SSBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.Locale;
import java.util.Map;

import static fn10.mods.stealthsecurity.StealthSecurity.MODID;

public class SSLangProvider extends LanguageProvider {
    public SSLangProvider(PackOutput output) {
        super(output, MODID, "en_us" /*technicly this is en_ca, but minecraft doesn't default to that.*/);
    }

    @Override
    protected void addTranslations() {
        for (Map.Entry<String, DeferredBlock<? extends Block>> entry : SSBlocks.blockLangs.entrySet()) {
            addBlock(entry.getValue(), entry.getKey());
        }
    }
}
