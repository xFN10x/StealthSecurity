package fn10.mods.stealthsecurity.content;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.Lightmap;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.ColorRGBA;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.startup.Server;
import net.neoforged.neoforge.client.IRenderableSection;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;

import java.awt.image.PackedColorModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;

import static fn10.mods.stealthsecurity.StealthSecurity.MODID;

@EventBusSubscriber(modid = MODID)
public class BlockBasedFiniraniumEvents {

    @SubscribeEvent
    public static void renderOverlay(RenderLevelStageEvent.AfterTranslucentBlocks event) {
        if (true) return;
        Minecraft mc = Minecraft.getInstance();
        ClientLevel level = mc.level;
        if (level == null) return;
        PoseStack poseStack = event.getPoseStack();
        Vec3 camPos = mc.getCameraEntity().getPosition(0);
        HashMap<BlockPos, Long> targetBlocks = new HashMap<>();
        AtomicReferenceArray<@Nullable LevelChunk> chunks = level.getChunkSource().storage.chunks;

        poseStack.pushPose();
        // Shift world origin to camera-relative coordinates
        poseStack.translate(-camPos.x, -camPos.y, -camPos.z);

        MultiBufferSource.BufferSource bufferSource = mc.renderBuffers().bufferSource();
        VertexConsumer consumer = bufferSource.getBuffer(RenderTypes.glintTranslucent());

        for (int i = 0; i < chunks.length(); i++) {
            LevelChunk chunk = chunks.get(i);
            if (chunk == null) continue;
            chunk.findBlocks(bs -> !bs.isAir(), (bs, bp) -> FiniraniumHelper.getFiniradiation(bp, level) != 0, (bp, bs) ->
            {
                Vector3f centerPos = bp.getCenter().toVector3f();
                centerPos.add(0,0.5f,0);
                consumer.addVertex(centerPos).setColor(255, 0, 0, 200)
                        .setUv(0, 0)
                        .setOverlay(OverlayTexture.NO_OVERLAY)
                        .setLight(LightCoordsUtil.FULL_BRIGHT);
                consumer.addVertex(centerPos.add(1,0,0)).setUv(0, 0)
                        .setOverlay(OverlayTexture.NO_OVERLAY)
                        .setLight(LightCoordsUtil.FULL_BRIGHT);
                consumer.addVertex(centerPos.add(0,0,1)).setUv(0, 0)
                        .setOverlay(OverlayTexture.NO_OVERLAY)
                        .setLight(LightCoordsUtil.FULL_BRIGHT);
                consumer.addVertex(centerPos.add(-1,0,0)).setUv(0, 0)
                        .setOverlay(OverlayTexture.NO_OVERLAY)
                        .setLight(LightCoordsUtil.FULL_BRIGHT);
            }
            );
        }

        // Flush immediately so the buffer draws during this stage
        bufferSource.endBatch(RenderTypes.glintTranslucent());
        poseStack.popPose();
    }

    @SubscribeEvent
    public static void explosion(ExplosionEvent.Detonate event) {
        Level level = event.getLevel();
        for (BlockPos pos : event.getAffectedBlocks()) {
            if (level.getBlockState(pos).isAir()) continue;
            handleBlockBroken(pos, level, true);
        }
    }

    private static void handleBlockBroken(BlockPos pos, LevelAccessor level, boolean rise) {
        Long finiradiation = FiniraniumHelper.getFiniradiation(pos, level);
        Vec3 centerPos = pos.getCenter();
        if (finiradiation > 500 && level instanceof ServerLevel slev) {
            for (int i = 0; i < 30; i++) {
                Vec3 randomPos = new Vec3(centerPos.x + Math.random() - 0.5,
                        centerPos.y + Math.random() - 0.5,
                        centerPos.z + Math.random() - 0.5);
                Vec3 direction = randomPos.subtract(centerPos).normalize().reverse();
                slev.sendParticles(ParticleTypes.REVERSE_PORTAL.getType(), true, true, randomPos.x, randomPos.y, randomPos.z, 2, 0, 0, 0, .3);
            }
        }
    }

    @SubscribeEvent
    public static void blockBroken(BlockEvent.BreakEvent event) {
        BlockPos pos = event.getPos();
        LevelAccessor level = event.getLevel();
        handleBlockBroken(pos, level, false);
    }
}
