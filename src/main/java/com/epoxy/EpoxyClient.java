package com.epoxy;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class EpoxyClient implements ClientModInitializer {

    public static final String MOD_ID = "epoxy";

    public static boolean blockESP = true;
    public static boolean storageESP = true;
    public static boolean suspiciousChunks = false;
    public static boolean adminWatchlist = false;
    public static boolean blockTracers = true;
    public static boolean storageTracers = true;

    public static boolean showChests = true;
    public static boolean showBarrels = true;
    public static boolean showShulkers = true;

    @Override
    public void onInitializeClient() {
        EpoxyEsp.initialize();
        EpoxyRender.initialize();

        var category = KeyBinding.Category.create(
            Identifier.of(MOD_ID, "main")
        );

        KeyBinding openMenu = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.epoxy.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                category
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.wasPressed()) {
                client.setScreen(new EpoxyScreen());
            }
        });
    }
}
