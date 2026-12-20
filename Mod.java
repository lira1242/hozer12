package dev.dexter.module;

import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Base class for every feature. Named Mod (not Module) to avoid clashing with java.lang.Module. */
public abstract class Mod {
    protected final MinecraftClient mc = MinecraftClient.getInstance();

    private final String name;
    private final int key;
    private boolean enabled;
    private final List<Setting> settings = new ArrayList<>();

    protected Mod(String name, int key) {
        this.name = name;
        this.key = key;
    }

    protected Setting add(Setting s) {
        settings.add(s);
        return s;
    }

    public String getName() { return name; }
    public int getKey() { return key; }
    public boolean isEnabled() { return enabled; }
    public List<Setting> getSettings() { return Collections.unmodifiableList(settings); }

    public void toggle() { setEnabled(!enabled); }

    public void setEnabled(boolean value) {
        if (value == enabled) return;
        enabled = value;
        if (value) onEnable(); else onDisable();
    }

    public void onTick() {}
    protected void onEnable() {}
    protected void onDisable() {}
}
