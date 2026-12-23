package fn10.mods.stealthsecurity.content.blockentities;

import com.mojang.datafixers.util.Pair;
import fn10.mods.stealthsecurity.reg.SSAttachments;
import fn10.mods.stealthsecurity.reg.SSBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class EndSickeningBlockEntity extends BlockEntity {
    public EndSickeningBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(SSBlockEntityTypes.END_SICKENING_BLOCK_ENTITY.get(), worldPosition, blockState);
    }

    // The signature of this method matches the signature of the BlockEntityTicker functional interface.
    public static void tick(Level level, BlockPos pos, BlockState state, EndSickeningBlockEntity blockEntity) {
        var tickEvery = 20;
        var strength = 100;
        var radius = strength / 6;
        if (level.getGameTime() % tickEvery == 0) {
            Vec3 origin = pos.getCenter();
            AABB area = AABB.ofSize(origin, radius, radius, radius);
            Iterable<BlockPos> blocks = BlockPos.betweenClosed(area);

            for (BlockPos bp : blocks) {
                if (level.getBlockState(bp).isAir()) continue;
                level.addAlwaysVisibleParticle(ParticleTypes.CRIT, bp.getX(), bp.getY(), bp.getZ(), 0, 1, 0);
                if (!(level instanceof ServerLevel)) continue;

                double dist = origin.distanceTo(bp.getCenter());
                addFiniradiationToBlockPos((long) (strength * (1 - (dist / radius))), bp, level);
            }
        }
    }

    public static void addFiniradiationToBlockPos(long amount, BlockPos pos, Level level) {
        Pair<ChunkAccess, BlockPos> pair = bpToLocalWithChunk(level, pos);
        addFiniradiationToLocalPos(amount, pair.getFirst(), pair.getSecond());
    }

    public static Long getFiniradiation(BlockPos pos, Level level) {
        return getFiniradiation(pos, level, null);
    }

    public static Long getFiniradiation(BlockPos pos, Level level, @Nullable Function<Pair<Long, BlockPos>, Pair<Long, BlockPos>> modify) {
        Pair<ChunkAccess, BlockPos> localPair = bpToLocalWithChunk(level, pos);
        ChunkAccess localChunk = localPair.getFirst();
        BlockPos localPos = localPair.getSecond();
        return getFiniradiation(localPos, localChunk, modify);
    }

    public static Long getFiniradiation(BlockPos localPos, ChunkAccess localChunk) {
        return getFiniradiation(localPos, localChunk, null);
    }

    public static Long getFiniradiation(BlockPos localPos, ChunkAccess localChunk, @Nullable Function<Pair<Long, BlockPos>, Pair<Long, BlockPos>> modify) {
        Long returning = 0L;
        List<Pair<Long, BlockPos>> data = localChunk.getData(SSAttachments.FINIRADIATION_CHUNK);
        ArrayList<Pair<Long, BlockPos>> newData = new ArrayList<>();
        for (Pair<Long, BlockPos> pair : data) {
            if (pair.getSecond().equals(localPos)) {
                returning = pair.getFirst();
                if (modify != null) {
                    Pair<Long, BlockPos> applied = modify.apply(pair);
                    returning = applied.getFirst();
                    newData.add(applied);
                }

                return returning;
            }
            newData.add(pair);
        }
        //reached if it didn't match any inside the pair
        if (modify != null) {
            Pair<Long, BlockPos> applied = modify.apply(Pair.of(0L, localPos));
            returning = applied.getFirst();
            newData.add(applied);
        }
        localChunk.setData(SSAttachments.FINIRADIATION_CHUNK, newData);
        return returning;
    }

    public static void addFiniradiationToLocalPos(long amount, ChunkAccess localChunk, BlockPos localPos) {
        getFiniradiation(localPos, localChunk, pair -> new Pair<>(pair.getFirst() + amount, pair.getSecond()));
    }

    public static @NonNull Pair<ChunkAccess, BlockPos> bpToLocalWithChunk(Level level, BlockPos bp) {
        ChunkAccess chunk = level.getChunk(bp);
        int localX = SectionPos.sectionRelative(bp.getX());
        int localY = bp.getY();
        int localZ = SectionPos.sectionRelative(bp.getZ());
        BlockPos localPos = new BlockPos(localX, localY, localZ);
        return Pair.of(chunk, localPos);
    }
}

