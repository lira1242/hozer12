package dev.dexter.module.impl;

import dev.dexter.module.Mod;
import org.lwjgl.glfw.GLFW;

public final class AutoRespawn extends Mod {
    public AutoRespawn() { super("AutoRespawn", GLFW.GLFW_KEY_K); }

    @Override
    public void onTick() {
        var p = mc.player;
        if (p != null && p.isDead()) p.requestRespawn();
    }
}
