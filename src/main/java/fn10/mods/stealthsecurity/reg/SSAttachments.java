package fn10.mods.stealthsecurity.reg;

import com.jcraft.jorbis.Block;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.UnboundedMapCodec;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import static fn10.mods.stealthsecurity.StealthSecurity.MODID;

public class SSAttachments {
    // Create the DeferredRegister for attachment types
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MODID);
    private static final StreamCodec<ByteBuf, Map<BlockPos, Long>> ENTRY_STREAM_CODEC = ByteBufCodecs.map(
            HashMap::new,
            BlockPos.STREAM_CODEC,
            ByteBufCodecs.LONG
    );
    private static final Codec<BlockPos> STRING_BLOCKPOS_CODEC = Codec.stringResolver(bp -> bp.getX()+"/" + bp.getY() + "/" +bp.getZ() + "/", str -> {
        String[] split = str.split("/");
        Integer x = Integer.valueOf(split[0]);
        Integer y = Integer.valueOf(split[1]);
        Integer z = Integer.valueOf(split[2]);
        return new BlockPos(x,y,z);
    });

    public static final Supplier<AttachmentType<Map<BlockPos, Long>>> FINIRADIATION_CHUNK = ATTACHMENT_TYPES.register(
            "finiradiation_chunk", () -> AttachmentType.builder(Map::<BlockPos, Long>of)
                    .sync(ENTRY_STREAM_CODEC)
                    .serialize(Codec.unboundedMap(STRING_BLOCKPOS_CODEC, Codec.LONG).fieldOf("finiradiation").xmap(HashMap::new, HashMap::new)).build()
    );

    public static void reg(IEventBus bus) { ATTACHMENT_TYPES.register(bus); }
}
