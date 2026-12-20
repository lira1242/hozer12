package dev.dexter.module.impl;

import dev.dexter.module.Mod;
import dev.dexter.module.Setting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.lwjgl.glfw.GLFW;

public final class EntityEsp extends Mod {
    private final Setting players = add(Setting.bool("Players", true));
    private final Setting mobs = add(Setting.bool("Mobs", true));

    public EntityEsp() { super("EntityEsp", GLFW.GLFW_KEY_U); }

    @Override
    public void onTick() {
        if (mc.world == null) return;
        for (Entity e : mc.world.getEntities()) {
            if (!(e instanceof LivingEntity) || e == mc.player || e instanceof ArmorStandEntity) continue;
            boolean want = e instanceof PlayerEntity ? players.getBool() : mobs.getBool();
            e.setGlowing(want);
        }
    }

    @Override
    protected void onDisable() {
        if (mc.world == null) return;
        for (Entity e : mc.world.getEntities()) {
            if (e instanceof LivingEntity && e != mc.player) e.setGlowing(false);
        }
    }
}
