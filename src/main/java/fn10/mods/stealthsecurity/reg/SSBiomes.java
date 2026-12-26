package fn10.mods.stealthsecurity.reg;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;

import static net.neoforged.neoforge.common.NeoForgeMod.MOD_ID;

public class SSBiomes {

    public static final ResourceKey<Biome> LOST_PLAINS = ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(MOD_ID, "lost_plains"));
}
