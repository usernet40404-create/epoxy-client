package com.epoxy;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;

public final class EpoxyEsp {

    private EpoxyEsp() {
    }

    public static void initialize() {
        WorldRenderEvents.AFTER_ENTITIES.register(context -> {
            // Storage ESP rendering will be added here.
        });
    }
}
