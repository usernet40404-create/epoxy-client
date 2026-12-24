package com.epoxy;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.block.Blocks;

public final class EpoxyEsp {

    private EpoxyEsp() {
    }

    public static void initialize() {
        WorldRenderEvents.AFTER_ENTITIES.register(context -> {
            if (!EpoxyClient.storageESP) return;

            // Storage ESP rendering will be added next.
            // Supported storage blocks:
            // Chests, barrels and shulker boxes.
        });
    }

    public static boolean isStorageBlock(
        net.minecraft.block.Block block
    ) {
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
