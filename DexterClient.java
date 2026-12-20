package dev.dexter;

import dev.dexter.module.Mod;
import dev.dexter.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class DexterClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("dexter");

    @Override
    public void onInitializeClient() {
        ModuleManager.init();
        ClientTickEvents.END_CLIENT_TICK.register(client -> ModuleManager.tick());

        HudRenderCallback.EVENT.register((ctx, tickCounter) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.options.hudHidden || mc.textRenderer == null) return;

            int y = 4;
            ctx.drawTextWithShadow(mc.textRenderer, "Dexter Client", 4, y, 0xFF55FFFF);
            y += 11;

            List<Mod> active = new ArrayList<>();
            for (Mod m : ModuleManager.all()) if (m.isEnabled()) active.add(m);
            active.sort(Comparator.comparingInt((Mod m) -> -mc.textRenderer.getWidth(m.getName())));
            for (Mod m : active) {
                ctx.drawTextWithShadow(mc.textRenderer, m.getName(), 4, y, 0xFFFFFFFF);
                y += 10;
            }
        });

        LOGGER.info("Dexter Client loaded with {} modules", ModuleManager.all().size());
    }
}
