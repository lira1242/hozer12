package dev.dexter.module.impl;

import dev.dexter.module.Mod;
import dev.dexter.module.Setting;
import org.lwjgl.glfw.GLFW;

public final class Fly extends Mod {
    private final Setting speed = add(Setting.num("Speed", 2.0, 0.5, 10));

    public Fly() { super("Fly", GLFW.GLFW_KEY_G); }

    @Override
    public void onTick() {
        var p = mc.player;
        if (p == null) return;
        var abilities = p.getAbilities();
        abilities.allowFlying = true;
        abilities.setFlySpeed((float) (speed.getNumber() * 0.05));
        if (!p.isOnGround()) abilities.flying = true;
    }

    @Override
    protected void onDisable() {
        var p = mc.player;
        if (p == null) return;
        var abilities = p.getAbilities();
        abilities.setFlySpeed(0.05f);
        if (!p.isCreative() && !p.isSpectator()) {
            abilities.allowFlying = false;
            abilities.flying = false;
        }
    }
}
