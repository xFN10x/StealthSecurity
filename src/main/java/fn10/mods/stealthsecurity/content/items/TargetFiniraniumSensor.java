package fn10.mods.stealthsecurity.content.items;

import fn10.mods.stealthsecurity.content.blockentities.EndSickeningBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class TargetFiniraniumSensor extends Item {
    public TargetFiniraniumSensor(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (context.getLevel().isClientSide()) return InteractionResult.SUCCESS;
        Level level = context.getLevel();
        BlockPos clickedBlockPos = context.getClickedPos();

        context.getPlayer().sendSystemMessage(Component.literal("Target block finiradiation: " + EndSickeningBlockEntity.getFiniradiation(clickedBlockPos, level)));
        return InteractionResult.SUCCESS;
    }
}
