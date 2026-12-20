package dev.dexter.module.impl;

import dev.dexter.module.Mod;
import dev.dexter.module.Setting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;

public final class KillAura extends Mod {
    private final Setting range = add(Setting.num("Range", 3.5, 2, 6));
    private final Setting players = add(Setting.bool("Players", true));
    private final Setting mobs = add(Setting.bool("Mobs", true));

    public KillAura() { super("KillAura", GLFW.GLFW_KEY_R); }

    @Override
    public void onTick() {
        var p = mc.player;
        var w = mc.world;
        if (p == null || w == null || mc.interactionManager == null || p.isDead()) return;
        if (mc.currentScreen != null) return;
        if (p.getAttackCooldownProgress(0.5f) < 1.0f) return;

        LivingEntity best = null;
        float bestDist = Float.MAX_VALUE;
        for (Entity e : w.getEntities()) {
            if (!(e instanceof LivingEntity living) || e == p || !living.isAlive()) continue;
            if (e instanceof ArmorStandEntity) continue;
            boolean isPlayer = e instanceof PlayerEntity;
            if (isPlayer ? !players.getBool() : !mobs.getBool()) continue;
            float dist = p.distanceTo(e);
            if (dist > range.getNumber() || dist >= bestDist) continue;
            best = living;
            bestDist = dist;
        }
        if (best == null) return;

        mc.interactionManager.attackEntity(p, best);
        p.swingHand(Hand.MAIN_HAND);
    }
}
