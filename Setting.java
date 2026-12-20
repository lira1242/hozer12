package dev.dexter.module;

public final class Setting {
    private final String name;
    private final boolean bool;
    private final double min;
    private final double max;
    private double value;

    private Setting(String name, boolean bool, double value, double min, double max) {
        this.name = name;
        this.bool = bool;
        this.value = value;
        this.min = min;
        this.max = max;
    }

    public static Setting num(String name, double def, double min, double max) {
        return new Setting(name, false, def, min, max);
    }

    public static Setting bool(String name, boolean def) {
        return new Setting(name, true, def ? 1 : 0, 0, 1);
    }

    public String getName() { return name; }
    public boolean isBool() { return bool; }
    public double getNumber() { return value; }
    public int getInt() { return (int) Math.round(value); }
    public boolean getBool() { return value >= 0.5; }

    public void setNumber(double v) { this.value = Math.max(min, Math.min(max, v)); }
    public void setBool(boolean b) { this.value = b ? 1 : 0; }
}
