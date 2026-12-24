package com.epoxy;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class EpoxyScreen extends Screen {

    public EpoxyScreen() {
        super(Text.literal("Epoxy Client"));
    }

    private void addToggle(
        String name,
        int x,
        int y,
        int width,
        boolean initial,
        java.util.function.Consumer<Boolean> setter
    ) {
        ButtonWidget button = ButtonWidget.builder(
            Text.literal(name + ": " + (initial ? "ON" : "OFF")),
            b -> {
                boolean next = !initial;
                setter.accept(next);
                b.setMessage(Text.literal(
                    name + ": " + (next ? "ON" : "OFF")
                ));
            }
        ).dimensions(x, y, width, 22).build();

        addDrawableChild(button);
    }

    @Override
    protected void init() {
        int center = width / 2;
        int left = center - 145;
        int right = center + 5;
        int top = height / 2 - 75;

        addToggle("Block ESP", left, top, 140,
            EpoxyClient.blockESP,
            v -> EpoxyClient.blockESP = v);

        addToggle("Block Tracers", right, top, 140,
            EpoxyClient.blockTracers,
            v -> EpoxyClient.blockTracers = v);

        addToggle("Storage ESP", left, top + 27, 140,
            EpoxyClient.storageESP,
            v -> EpoxyClient.storageESP = v);

        addToggle("Storage Tracers", right, top + 27, 140,
            EpoxyClient.storageTracers,
            v -> EpoxyClient.storageTracers = v);

        addToggle("Suspicious Chunks", left, top + 54, 140,
            EpoxyClient.suspiciousChunks,
            v -> EpoxyClient.suspiciousChunks = v);

        addToggle("Admin Watchlist", right, top + 54, 140,
            EpoxyClient.adminWatchlist,
            v -> EpoxyClient.adminWatchlist = v);

        addToggle("Chests", left, top + 81, 140,
            EpoxyClient.showChests,
            v -> EpoxyClient.showChests = v);

        addToggle("Barrels", right, top + 81, 140,
            EpoxyClient.showBarrels,
            v -> EpoxyClient.showBarrels = v);

        addToggle("Shulker Boxes", left, top + 108, 140,
            EpoxyClient.showShulkers,
            v -> EpoxyClient.showShulkers = v);

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Done"),
            b -> close()
        ).dimensions(center - 60, top + 135, 120, 22).build());
    }

    @Override
    public void render(
        DrawContext context,
        int mouseX,
        int mouseY,
        float delta
    ) {
        context.fill(0, 0, width, height, 0xE610101A);

        int center = width / 2;

        context.drawCenteredTextWithShadow(
            textRenderer,
            Text.literal("EPOXY CLIENT"),
            center,
            height / 2 - 103,
            0xFFAA66FF
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            Text.literal("MODULAR MINECRAFT CLIENT"),
            center,
            height / 2 - 89,
            0xFFAAAAAA
        );

        super.render(context, mouseX, mouseY, delta);
    }
}
