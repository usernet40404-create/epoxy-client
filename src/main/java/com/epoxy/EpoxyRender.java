package com.epoxy;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.util.Identifier;

public final class EpoxyRender {

    private EpoxyRender() {}

    public static final RenderPipeline THROUGH_WALLS =
        RenderPipelines.register(
            RenderPipeline.builder(RenderPipelines.DEBUG_FILLED_SNIPPET)
                .withLocation(Identifier.of(
                    "epoxy",
                    "pipeline/storage_esp"
                ))
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                .build()
        );

    public static void initialize() {
        // Rendering will be connected next.
    }
}
