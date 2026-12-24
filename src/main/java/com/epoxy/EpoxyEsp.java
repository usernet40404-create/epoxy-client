package com.epoxy;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.render.WorldRenderer;

public final class EpoxyEsp {

    public static final int ESP_RANGE = 64;

    private EpoxyEsp() {}

    public static void initialize() {
        WorldRenderEvents.AFTER_ENTITIES.register(context -> {
            MinecraftClient client = MinecraftClient.getInstance();

            if (client.world == null || client.player == null) return;
            if (!EpoxyClient.storageESP) return;

            Camera camera = context.camera();
            Vec3d cameraPos = camera.getPos();
            BlockPos playerPos = client.player.getBlockPos();

            MatrixStack matrices = context.matrices();
            VertexConsumerProvider consumers = context.consumers();

            if (matrices == null || consumers == null) return;

            matrices.push();
            matrices.translate(
                -cameraPos.x,
                -cameraPos.y,
                -cameraPos.z
            );

            VertexConsumer lines =
                consumers.getBuffer(RenderLayer.getLines());

            BlockPos.Mutable pos = new BlockPos.Mutable();

            int range = ESP_RANGE;

            for (int x = -range; x <= range; x++) {
                for (int y = -range; y <= range; y++) {
                    for (int z = -range; z <= range; z++) {

                        pos.set(
                            playerPos.getX() + x,
                            playerPos.getY() + y,
                            playerPos.getZ() + z
                        );

                        if (playerPos.getSquaredDistance(pos) >
                            range * range) continue;

                        Block block = client.world.getBlockState(pos)
                            .getBlock();

                        if (!isStorageBlock(block)) continue;

                        Box box = new Box(pos);

                        WorldRenderer.drawBox(
                            matrices,
                            lines,
                            box,
                            0.7f,
                            0.2f,
                            1.0f,
                            1.0f
                        );
                    }
                }
            }

            matrices.pop();
        });
    }

    public static boolean isStorageBlock(Block block) {
        return
            (EpoxyClient.showChests &&
                (block == Blocks.CHEST ||
                 block == Blocks.TRAPPED_CHEST)) ||

            (EpoxyClient.showBarrels &&
                block == Blocks.BARREL) ||

            (EpoxyClient.showShulkers &&
                block == Blocks.SHULKER_BOX);
    }
}
