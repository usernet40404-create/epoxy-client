package com.epoxy;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.util.Identifier;

public final class EpoxyRender {

    private EpoxyRender() {}

    private static final RenderPipeline STORAGE_THROUGH_WALLS =
        RenderPipeline.builder(RenderPipelines.DEBUG_FILLED_SNIPPET)
            .withLocation(
                Identifier.of("epoxy", "pipeline/storage_through_walls")
            )
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .build();

    public static void initialize() {
        // Rendering registration will be added next.
    }
}
