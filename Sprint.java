package dev.dexter.module.impl;

import dev.dexter.module.Mod;
import org.lwjgl.glfw.GLFW;

public final class Sprint extends Mod {
    public Sprint() { super("Sprint", GLFW.GLFW_KEY_H); }

    @Override
    public void onTick() {
        var p = mc.player;
        if (p == null) return;
        if (mc.options.forwardKey.isPressed()
                && !p.isSneaking()
                && !p.horizontalCollision
                && p.getHungerManager().getFoodLevel() > 6) {
            p.setSprinting(true);
        }
    }
}
