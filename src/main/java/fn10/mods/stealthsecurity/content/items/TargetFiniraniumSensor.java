package fn10.mods.stealthsecurity.content.items;

import com.mojang.datafixers.util.Pair;
import fn10.mods.stealthsecurity.reg.SSAttachments;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class TargetFiniraniumSensor extends Item {
    public TargetFiniraniumSensor(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (context.getLevel().isClientSide()) return InteractionResult.SUCCESS;
        Level level = context.getLevel();
        BlockPos clickedBlockPos = context.getClickedPos();
        ChunkAccess chunk = level.getChunk(clickedBlockPos);
        int localX = SectionPos.sectionRelative(clickedBlockPos.getX());
        int localY = clickedBlockPos.getY();
        int localZ = SectionPos.sectionRelative(clickedBlockPos.getZ());

        List<Pair<Long, BlockPos>> finiraniumData = chunk.getData(SSAttachments.FINIRADIATION_CHUNK);
        for (Pair<Long, BlockPos> pair : finiraniumData) {
            if (pair.getSecond().equals(new BlockPos(localX, localY, localZ))) {
                context.getPlayer().sendSystemMessage(Component.literal("Target block finiradium: " + pair.getFirst()));
                return InteractionResult.SUCCESS;
            }
        }
        context.getPlayer().sendSystemMessage(Component.literal("Block not irradiated."));
        return InteractionResult.SUCCESS;
    }
}
