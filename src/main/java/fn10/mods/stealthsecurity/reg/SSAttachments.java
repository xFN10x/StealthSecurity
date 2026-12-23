package fn10.mods.stealthsecurity.reg;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import static fn10.mods.stealthsecurity.StealthSecurity.MODID;

public class SSAttachments {
    // Create the DeferredRegister for attachment types
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MODID);

    public static final Supplier<AttachmentType<List<Pair<Long, BlockPos>>>> FINIRADIATION_CHUNK = ATTACHMENT_TYPES.register(
            "finiradiation_chunk", () -> AttachmentType.builder((Supplier<List<Pair<Long, BlockPos>>>) List::of).serialize(Codec.list(Codec.pair(Codec.LONG, BlockPos.CODEC)).fieldOf("finiradiation_chunk")).build()
    );

    public static void reg(IEventBus bus) { ATTACHMENT_TYPES.register(bus); }
}
