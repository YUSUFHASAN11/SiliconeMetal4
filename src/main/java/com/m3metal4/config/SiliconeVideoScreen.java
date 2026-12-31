package com.m3metal4.config;
import java.util.List;
import java.util.function.*;
import net.minecraft.client.*;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.VideoSettingsScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ParticleStatus;

public final class SiliconeVideoScreen extends Screen {
    public static boolean bypassOnce = false;
    public enum Tab { GENERAL("General"), QUALITY("Quality"), PERFORMANCE("Performance"), HUD("HUD & Telemetry"); final String title; Tab(String t){title=t;} }
    private final Screen parent;
    private Tab currentTab = Tab.GENERAL;
    public SiliconeVideoScreen(Screen parent) { super(Component.literal("SiliconeMetal4 — Video Settings")); this.parent = parent; }
    @Override protected void init() {
        clearWidgets();
        Minecraft mc = Minecraft.getInstance(); Options opts = mc.options;
        M3Metal4Config.UiTheme th = M3Metal4Config.uiTheme; String p = th.primaryCode, s = th.secondaryCode;
        int panelW = Math.min(470, this.width - 32), left = (this.width - panelW) / 2, top = 34;
        Tab[] tabs = Tab.values(); int tabW = (panelW - (tabs.length - 1) * 4) / tabs.length;
        for (int i = 0; i < tabs.length; i++) {
            Tab t = tabs[i]; boolean active = (t == currentTab);
            addRenderableWidget(Button.builder(Component.literal(active ? p + "§l▶ " + t.title : s + t.title), b -> { this.currentTab = t; this.init(); }).bounds(left + i * (tabW + 4), top, tabW, 20).build());
        }
        int y = top + 28, rowH = 22;
        switch (currentTab) {
            case GENERAL -> {
                addRenderableWidget(intSlider(left, y, panelW, 20, "Render Distance", " chunks", opts.renderDistance(), 2, 32, p)); y += rowH;
                addRenderableWidget(intSlider(left, y, panelW, 20, "Simulation Distance", " chunks", opts.simulationDistance(), 5, 32, p)); y += rowH;
                addRenderableWidget(fpsSlider(left, y, panelW, 20, opts.framerateLimit(), p)); y += rowH;
                addRenderableWidget(boolButton(left, y, panelW, 20, "VSync", opts.enableVsync(), p, s)); y += rowH;
                addRenderableWidget(percentSlider(left, y, panelW, 20, "Brightness", opts.gamma(), 0.0, 1.0, p)); y += rowH;
                addRenderableWidget(toggleCfg(left, y, panelW, 20, "Built-In Fullbright", () -> M3Metal4Config.fullbright, v -> M3Metal4Config.fullbright = v, p, s)); y += rowH;
                addRenderableWidget(Button.builder(Component.literal("§fMenu Theme Color: " + p + "§l" + th.label), b -> { M3Metal4Config.UiTheme[] v = M3Metal4Config.UiTheme.values(); M3Metal4Config.uiTheme = v[(M3Metal4Config.uiTheme.ordinal() + 1) % v.length]; M3Metal4Config.save(); this.init(); }).bounds(left, y, panelW, 20).build());
            }
            case QUALITY -> {
                addRenderableWidget(enumButton(left, y, panelW, 20, "Clouds", opts.cloudStatus(), List.of(CloudStatus.OFF, CloudStatus.FAST, CloudStatus.FANCY), p)); y += rowH;
                addRenderableWidget(enumButton(left, y, panelW, 20, "Particles", opts.particles(), List.of(ParticleStatus.ALL, ParticleStatus.DECREASED, ParticleStatus.MINIMAL), p)); y += rowH;
                addRenderableWidget(percentSlider(left, y, panelW, 20, "Entity Distance", opts.entityDistanceScaling(), 0.5, 5.0, p)); y += rowH;
                addRenderableWidget(Button.builder(Component.literal("§fSilicone Shaders: " + p + "§l" + M3Metal4Config.shaderPreset.label), b -> { M3Metal4Config.ShaderPreset[] v = M3Metal4Config.ShaderPreset.values(); M3Metal4Config.shaderPreset = v[(M3Metal4Config.shaderPreset.ordinal() + 1) % v.length]; M3Metal4Config.save(); this.init(); }).bounds(left, y, panelW, 20).build()); y += rowH;
                addRenderableWidget(toggleCfg(left, y, panelW, 20, "Handheld Dynamic Lights (Main/Offhand)", () -> M3Metal4Config.dynamicLights, v -> M3Metal4Config.dynamicLights = v, p, s));
            }
            case PERFORMANCE -> {
                addRenderableWidget(Button.builder(Component.literal("§fApple Silicon Core Profile: " + p + "§l" + M3Metal4Config.powerProfile.label), b -> { AppleSiliconPower.Profile[] v = AppleSiliconPower.Profile.values(); M3Metal4Config.powerProfile = v[(M3Metal4Config.powerProfile.ordinal() + 1) % v.length]; M3Metal4Config.save(); this.init(); }).bounds(left, y, panelW, 20).build()); y += rowH;
                addRenderableWidget(Button.builder(Component.literal(p + "Balanced = All 8 Cores (4P+4E, 2,000+ FPS) " + s + "| " + p + "Efficiency = Travel Battery Saver"), b -> {}).bounds(left, y, panelW, 20).build());
            }
            case HUD -> {
                addRenderableWidget(Button.builder(Component.literal("§fBottom-Right Telemetry: " + p + "§l" + M3Metal4Config.hudMode.label), b -> { M3Metal4Config.HudMode[] v = M3Metal4Config.HudMode.values(); M3Metal4Config.hudMode = v[(M3Metal4Config.hudMode.ordinal() + 1) % v.length]; M3Metal4Config.save(); this.init(); }).bounds(left, y, panelW, 20).build()); y += rowH;
                addRenderableWidget(toggleCfg(left, y, panelW, 20, "Show GPU & Metal 4 Header", () -> M3Metal4Config.showDevice, v -> M3Metal4Config.showDevice = v, p, s)); y += rowH;
                addRenderableWidget(toggleCfg(left, y, panelW, 20, "Show Engine & ICB Counters", () -> M3Metal4Config.showCounters, v -> M3Metal4Config.showCounters = v, p, s));
            }
        }
        int bottomY = this.height - 26, halfW = (panelW - 6) / 2;
        addRenderableWidget(Button.builder(Component.literal(s + "Vanilla Video Settings..."), b -> { bypassOnce = true; mc.setScreenAndShow(new VideoSettingsScreen(this, mc, opts)); }).bounds(left, bottomY, halfW, 20).build());
        addRenderableWidget(Button.builder(Component.literal(p + "§l✓ Apply & Done"), b -> { opts.save(); M3Metal4Config.save(); mc.setScreenAndShow(this.parent); }).bounds(left + halfW + 6, bottomY, halfW, 20).build());
    }
    @Override public void extractBackground(GuiGraphicsExtractor g, int mx, int my, float d) {
        super.extractBackground(g, mx, my, d); M3Metal4Config.UiTheme th = M3Metal4Config.uiTheme;
        int panelW = Math.min(470, this.width - 32), left = (this.width - panelW) / 2, top = 26, bot = this.height - 32;
        g.fill(left - 10, top, left + panelW + 10, bot, th.bgColor); g.fill(left - 10, top, left + panelW + 10, top + 2, th.topBar);
        g.fill(left - 10, bot - 2, left + panelW + 10, bot, th.bottomBar); g.fill(left - 10, top, left - 9, bot, th.sideBorder);
        g.fill(left + panelW + 9, top, left + panelW + 10, bot, th.sideBorder); g.fill(left - 6, 58, left + panelW + 6, 59, th.divider);
    }
    private static AbstractSliderButton intSlider(int x, int y, int w, int h, String l, String suf, OptionInstance<Integer> o, int min, int max, String p) {
        return new AbstractSliderButton(x, y, w, h, Component.literal("§f" + l + ": " + p + "§l" + o.get() + suf), (o.get() - min) / (double)(max - min)) {
            @Override protected void updateMessage() { setMessage(Component.literal("§f" + l + ": " + p + "§l" + (min + (int)Math.round(value * (max - min))) + suf)); }
            @Override protected void applyValue() { o.set(min + (int)Math.round(value * (max - min))); }
        };
    }
    private static AbstractSliderButton fpsSlider(int x, int y, int w, int h, OptionInstance<Integer> o, String p) {
        int c = o.get();
        return new AbstractSliderButton(x, y, w, h, Component.literal(c >= 260 ? "§fMax Framerate: " + p + "§lUnlimited" : "§fMax Framerate: " + p + "§l" + c + " FPS"), c >= 260 ? 1.0 : (c - 10) / 250.0) {
            @Override protected void updateMessage() { int v = 10 + (int)Math.round(value * 25) * 10; setMessage(Component.literal(v >= 260 ? "§fMax Framerate: " + p + "§lUnlimited" : "§fMax Framerate: " + p + "§l" + v + " FPS")); }
            @Override protected void applyValue() { o.set(10 + (int)Math.round(value * 25) * 10); }
        };
    }
    private static AbstractSliderButton percentSlider(int x, int y, int w, int h, String l, OptionInstance<Double> o, double min, double max, String p) {
        return new AbstractSliderButton(x, y, w, h, Component.literal("§f" + l + ": " + p + "§l" + (int)Math.round(o.get() * 100) + "%"), (o.get() - min) / (max - min)) {
            @Override protected void updateMessage() { setMessage(Component.literal("§f" + l + ": " + p + "§l" + (int)Math.round((min + value * (max - min)) * 100) + "%")); }
            @Override protected void applyValue() { o.set(min + value * (max - min)); }
        };
    }
    private Button boolButton(int x, int y, int w, int h, String l, OptionInstance<Boolean> o, String p, String s) {
        return Button.builder(Component.literal("§f" + l + ": " + (o.get() ? p + "§lON" : s + "OFF")), b -> { o.set(!o.get()); init(); }).bounds(x, y, w, h).build();
    }
    private <T> Button enumButton(int x, int y, int w, int h, String l, OptionInstance<T> o, List<T> v, String p) {
        return Button.builder(Component.literal("§f" + l + ": " + p + "§l" + o.get()), b -> { o.set(v.get((v.indexOf(o.get()) + 1) % v.size())); init(); }).bounds(x, y, w, h).build();
    }
    private Button toggleCfg(int x, int y, int w, int h, String l, BooleanSupplier g, Consumer<Boolean> st, String p, String s) {
        return Button.builder(Component.literal("§f" + l + ": " + (g.getAsBoolean() ? p + "§lON" : s + "OFF")), b -> { st.accept(!g.getAsBoolean()); M3Metal4Config.save(); init(); }).bounds(x, y, w, h).build();
    }
}
