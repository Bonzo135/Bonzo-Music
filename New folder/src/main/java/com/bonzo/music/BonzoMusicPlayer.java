package com.bonzo.music;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;
import java.awt.Desktop;
import java.net.URI;

public final class BonzoMusicPlayer implements ClientModInitializer {
    private boolean wasPressed;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            long window = client.getWindow().getWindow();
            boolean pressed = client.screen == null && GLFW.glfwGetKey(window, GLFW.GLFW_KEY_O) == GLFW.GLFW_PRESS;
            if (pressed && !wasPressed) {
                client.setScreenAndShow(new BonzoMusicScreen());
            }
            wasPressed = pressed;
        });
    }

    static void openYouTubeSearch(String query) throws Exception {
        if (!Desktop.isDesktopSupported()) throw new IllegalStateException("No desktop browser is available");
        Desktop.getDesktop().browse(URI.create("https://www.youtube.com/results?search_query="
            + java.net.URLEncoder.encode(query, java.nio.charset.StandardCharsets.UTF_8)));
    }

    static void sendMediaKey(int keyCode) throws Exception {
        java.awt.Robot robot = new java.awt.Robot();
        robot.keyPress(keyCode);
        robot.keyRelease(keyCode);
    }
}