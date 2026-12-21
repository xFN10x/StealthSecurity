package fn10.mods.stealthsecurity.content.blockentities;

import com.mojang.datafixers.util.Pair;
import fn10.mods.stealthsecurity.reg.SSAttachments;
import fn10.mods.stealthsecurity.reg.SSBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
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
        var radius = strength / 12;
        if (level.getGameTime() % 20 == 0) {
            Vec3 origin = pos.getCenter();
            AABB area = AABB.ofSize(origin, radius, radius, radius);
            Stream<BlockPos> blocks = BlockPos.betweenClosedStream(area);
            Stream<BlockPos> validBlocks = blocks.filter(bp -> !(level.getBlockState(bp).isAir()));
            //TODO: add specific block finiradium resistance
            validBlocks.parallel().forEach(bp -> {
                ChunkAccess chunk = level.getChunk(bp);
                int localX = SectionPos.sectionRelative(bp.getX());
                int localY = bp.getY();
                int localZ = SectionPos.sectionRelative(bp.getZ());
                List<Pair<Long, BlockPos>> data = chunk.getData(SSAttachments.FINIRADIATION_CHUNK);
                ArrayList<Pair<Long, BlockPos>> newData = new ArrayList<>();
                for (Pair<Long, BlockPos> pair : data) {
                    if (pair.getSecond().equals(new BlockPos(localX, localY, localZ))) {
                        double dist = origin.distanceTo(bp.getCenter());
                        newData.add(new Pair<>(pair.getFirst() + (long) (strength * (dist / radius)), pair.getSecond()));
                        continue;
                    }
                    newData.add(pair);
                }
                chunk.setData(SSAttachments.FINIRADIATION_CHUNK, newData);
            });
        }
    }
}
