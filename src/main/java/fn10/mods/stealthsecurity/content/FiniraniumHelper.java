package fn10.mods.stealthsecurity.content;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import fn10.mods.stealthsecurity.reg.SSAttachments;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.chunk.ChunkAccess;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class FiniraniumHelper {
    public static void addFiniradiationToBlockPos(long amount, BlockPos pos, Level level) {
        Pair<ChunkAccess, BlockPos> pair = bpToLocalWithChunk(level, pos);
        addFiniradiationToLocalPos(amount, pair.getFirst(), pair.getSecond());
    }

    public static Long getFiniradiation(BlockPos pos, LevelAccessor level) {
        return getFiniradiation(pos.immutable(), level, null);
    }

    public static Long getFiniradiation(BlockPos pos, LevelAccessor level, @Nullable Function<Long, Long>  modify) {
        Pair<ChunkAccess, BlockPos> localPair = bpToLocalWithChunk(level, pos.immutable());
        ChunkAccess localChunk = localPair.getFirst();
        BlockPos localPos = localPair.getSecond();
        return getFiniradiation(localPos, localChunk, modify);
    }

    public static Long getFiniradiation(BlockPos localPos, ChunkAccess localChunk) {
        return getFiniradiation(localPos.immutable(), localChunk, null);
    }

    protected static HashMap<Integer, ImmutableList<Pair<Long, BlockPos>>> finiradationCache;

    public static Long getFiniradiation(BlockPos localPos, ChunkAccess localChunk, @Nullable Function<Long, Long> modify) {
        Map<BlockPos, Long> data = new HashMap<>(localChunk.getData(SSAttachments.FINIRADIATION_CHUNK));
        Long returning = data.getOrDefault(localPos, 0L);
        if (modify == null) return returning;
        data.put(localPos, modify.apply(returning));
        localChunk.setData(SSAttachments.FINIRADIATION_CHUNK, data);
        return returning;
    }

    public static void addFiniradiationToLocalPos(long amount, ChunkAccess localChunk, BlockPos localPos) {
        getFiniradiation(localPos.immutable(), localChunk, before -> before + amount);
    }

    public static @NonNull Pair<ChunkAccess, BlockPos> bpToLocalWithChunk(LevelAccessor level, BlockPos bp) {
        ChunkAccess chunk = level.getChunk(bp);
        int localX = SectionPos.sectionRelative(bp.getX());
        int localY = bp.getY();
        int localZ = SectionPos.sectionRelative(bp.getZ());
        BlockPos localPos = new BlockPos(localX, localY, localZ);
        return Pair.of(chunk, localPos);
    }
}
