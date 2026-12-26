package fn10.mods.stealthsecurity.content.blockentities;

import fn10.mods.stealthsecurity.content.FiniraniumHelper;
import fn10.mods.stealthsecurity.reg.SSBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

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
                FiniraniumHelper.addFiniradiationToBlockPos((long) (strength * (1 - (dist / radius))), bp, level);
            }
        }
    }

}

