package dev.dexter.module.impl;

import dev.dexter.module.Mod;
import dev.dexter.module.Setting;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;

public final class AutoTotem extends Mod {
    private final Setting delay = add(Setting.num("Delay (ticks)", 2, 0, 20));
    private int cooldown;

    public AutoTotem() { super("AutoTotem", GLFW.GLFW_KEY_Y); }

    @Override
    protected void onEnable() { cooldown = 0; }

    @Override
    public void onTick() {
        var p = mc.player;
        if (p == null || mc.interactionManager == null || mc.currentScreen != null) return;

        if (p.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
            cooldown = 0;
            return;
        }
        if (cooldown++ < delay.getInt()) return;

        int slot = -1;
        for (int i = 0; i < 36; i++) {
            if (p.getInventory().getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
                slot = i;
                break;
            }
        }
        if (slot < 0) return;

        // inventory index 0-8 = hotbar (handler slots 36-44), 9-35 = main inventory (handler slots 9-35)
        int handlerSlot = slot < 9 ? slot + 36 : slot;
        mc.interactionManager.clickSlot(p.playerScreenHandler.syncId, handlerSlot, 40, SlotActionType.SWAP, p);
        cooldown = 0;
    }
}
