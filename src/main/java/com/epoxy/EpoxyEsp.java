package com.epoxy;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;

public final class EpoxyEsp {

    public static final int ESP_RANGE = 64;

    private EpoxyEsp() {}

    public static void initialize() {
        WorldRenderEvents.AFTER_ENTITIES.register(context -> {
            if (!EpoxyClient.storageESP) return;

            // Storage highlighting will be rendered here.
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
