package dev.dexter.module.impl;

import dev.dexter.module.Mod;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import org.lwjgl.glfw.GLFW;

public final class ItemEsp extends Mod {
    public ItemEsp() { super("ItemEsp", GLFW.GLFW_KEY_I); }

    @Override
    public void onTick() {
        if (mc.world == null) return;
        for (Entity e : mc.world.getEntities()) {
            if (e instanceof ItemEntity) e.setGlowing(true);
        }
    }

    @Override
    protected void onDisable() {
        if (mc.world == null) return;
        for (Entity e : mc.world.getEntities()) {
            if (e instanceof ItemEntity) e.setGlowing(false);
        }
    }
}
