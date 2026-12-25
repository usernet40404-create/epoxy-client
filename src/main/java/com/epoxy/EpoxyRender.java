package com.epoxy;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;

public final class EpoxyRender {

    private EpoxyRender() {}

    public static void initialize() {
        WorldRenderEvents.BEFORE_TRANSLUCENT.register(context -> {
            // Storage ESP drawing will be added here.
        });
    }
}
