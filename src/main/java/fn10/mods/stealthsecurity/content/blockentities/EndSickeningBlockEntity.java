package fn10.mods.stealthsecurity.content.blockentities;

import com.mojang.datafixers.util.Pair;
import fn10.mods.stealthsecurity.reg.SSAttachments;
import fn10.mods.stealthsecurity.reg.SSBlockEntityTypes;
import net.minecraft.client.particle.Particle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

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
                level.addAlwaysVisibleParticle(ParticleTypes.CRIT, bp.getX(), bp.getY(), bp.getZ(),0,1,0);
                if (!(level instanceof ServerLevel)) continue;
                ChunkAccess chunk = level.getChunk(bp);
                int localX = SectionPos.sectionRelative(bp.getX());
                int localY = bp.getY();
                int localZ = SectionPos.sectionRelative(bp.getZ());
                BlockPos localPos = new BlockPos(localX, localY, localZ);
                List<Pair<Long, BlockPos>> data = chunk.getData(SSAttachments.FINIRADIATION_CHUNK);
                ArrayList<Pair<Long, BlockPos>> newData = new ArrayList<>();
                double dist = origin.distanceTo(bp.getCenter());
                boolean addedYet = false;
                long amount = (long) (strength * (1 - (dist / radius)));
                for (Pair<Long, BlockPos> pair : data) {
                    if (pair.getSecond().equals(localPos)) {
                        newData.add(new Pair<>(pair.getFirst() + amount, pair.getSecond()));
                        addedYet = true;
                        continue;
                    }
                    newData.add(pair);
                }
                if (!addedYet) {
                    newData.add(new Pair<>(amount, localPos));
                }
                chunk.setData(SSAttachments.FINIRADIATION_CHUNK, newData);
            }
        }
    }
}
