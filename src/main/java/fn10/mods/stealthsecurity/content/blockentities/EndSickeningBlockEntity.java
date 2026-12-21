package fn10.mods.stealthsecurity.content.blockentities;

import fn10.mods.stealthsecurity.reg.SSBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class EndSickeningBlockEntity extends BlockEntity {
    public EndSickeningBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(SSBlockEntityTypes.END_SICKENING_BLOCK_ENTITY.get(), worldPosition, blockState);
    }

    // The signature of this method matches the signature of the BlockEntityTicker functional interface.
    public static void tick(Level level, BlockPos pos, BlockState state, EndSickeningBlockEntity blockEntity) {
        var tickEvery = 20;
        if (level.getGameTime() % 20 == 0) {

        }
    }
}
