package dev.dexter.module;

import dev.dexter.DexterClient;
import dev.dexter.module.impl.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ModuleManager {
    private static final List<Mod> MODS = new ArrayList<>();
    private static final Map<Mod, Boolean> WAS_DOWN = new HashMap<>();

    private ModuleManager() {}

    public static void init() {
        MODS.add(new KillAura());
        MODS.add(new AutoTotem());
        MODS.add(new EntityEsp());
        MODS.add(new ItemEsp());
        MODS.add(new Fullbright());
        MODS.add(new Fly());
        MODS.add(new Sprint());
        MODS.add(new AutoRespawn());
    }

    public static List<Mod> all() {
        return Collections.unmodifiableList(MODS);
    }

    public static void tick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.getWindow() == null) return;
        long window = mc.getWindow().getHandle();

        for (Mod m : MODS) {
            boolean down = mc.currentScreen == null
                    && GLFW.glfwGetKey(window, m.getKey()) == GLFW.GLFW_PRESS;
            boolean was = WAS_DOWN.getOrDefault(m, false);
            WAS_DOWN.put(m, down);

            if (down && !was) {
                m.toggle();
                if (mc.inGameHud != null) {
                    mc.inGameHud.setOverlayMessage(
                            Text.literal(m.getName() + (m.isEnabled() ? " ON" : " OFF")), false);
                }
            }

            if (m.isEnabled() && mc.player != null && mc.world != null) {
                try {
                    m.onTick();
                } catch (RuntimeException e) {
                    DexterClient.LOGGER.error("Module {} crashed and was disabled", m.getName(), e);
                    m.setEnabled(false);
                }
            }
        }
    }
}
