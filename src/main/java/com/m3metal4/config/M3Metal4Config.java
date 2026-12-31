package com.m3metal4.config;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.*;
import java.util.Properties;

public final class M3Metal4Config {
    public enum HudMode { F3_ONLY("F3 Debug Screen Only"), ALWAYS_ON("Always Visible (Mini HUD)"), HIDDEN("Hidden"); public final String label; HudMode(String l){label=l;} @Override public String toString(){return label;} }
    public enum UiTheme {
        AQUA_BLUE("Aqua Blue (Default)", "§b", "§3", 0xD4071926, 0xFF38BDF8, 0xFF22D3EE, 0x8838BDF8, 0x6622D3EE),
        LIGHT_GREEN("Light Green / Mint", "§a", "§2", 0xD4071F17, 0xFF4ADE80, 0xFF34D399, 0x884ADE80, 0x6634D399);
        public final String label, primaryCode, secondaryCode; public final int bgColor, topBar, bottomBar, sideBorder, divider;
        UiTheme(String l, String p, String s, int bg, int t, int b, int sd, int dv) { label=l; primaryCode=p; secondaryCode=s; bgColor=bg; topBar=t; bottomBar=b; sideBorder=sd; divider=dv; }
        @Override public String toString(){return label;}
    }
    public enum ShaderPreset { OFF("OFF (Default — Max FPS)"), SILICONE_LITE("Silicone Lite (Warm Bloom & Haze)"), SILICONE_VIBRANT("Silicone Vibrant (Godrays & Grading)"); public final String label; ShaderPreset(String l){label=l;} @Override public String toString(){return label;} }

    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("m3metal4.properties");
    public static AppleSiliconPower.Profile powerProfile = AppleSiliconPower.Profile.BALANCED;
    public static HudMode hudMode = HudMode.F3_ONLY;
    public static UiTheme uiTheme = UiTheme.AQUA_BLUE;
    public static ShaderPreset shaderPreset = ShaderPreset.OFF;
    public static boolean fullbright = false, dynamicLights = false, showDevice = true, showTimings = true, showCounters = true;

    static { load(); }
    public static void load() {
        if (!Files.exists(FILE)) { save(); return; }
        try (var in = Files.newInputStream(FILE)) {
            Properties p = new Properties(); p.load(in);
            powerProfile = AppleSiliconPower.Profile.valueOf(p.getProperty("powerProfile", "BALANCED"));
            hudMode = HudMode.valueOf(p.getProperty("hudMode", "F3_ONLY"));
            uiTheme = UiTheme.valueOf(p.getProperty("uiTheme", "AQUA_BLUE"));
            shaderPreset = ShaderPreset.valueOf(p.getProperty("shaderPreset", "OFF"));
            fullbright = Boolean.parseBoolean(p.getProperty("fullbright", "false"));
            dynamicLights = Boolean.parseBoolean(p.getProperty("dynamicLights", "false"));
            showDevice = Boolean.parseBoolean(p.getProperty("showDevice", "true"));
            showTimings = Boolean.parseBoolean(p.getProperty("showTimings", "true"));
            showCounters = Boolean.parseBoolean(p.getProperty("showCounters", "true"));
        } catch (Throwable ignored) {}
        AppleSiliconPower.applyToCurrentThread(powerProfile);
    }
    public static void save() {
        AppleSiliconPower.applyToCurrentThread(powerProfile);
        try {
            Files.createDirectories(FILE.getParent());
            Properties p = new Properties();
            p.setProperty("powerProfile", powerProfile.name()); p.setProperty("hudMode", hudMode.name());
            p.setProperty("uiTheme", uiTheme.name()); p.setProperty("shaderPreset", shaderPreset.name());
            p.setProperty("fullbright", Boolean.toString(fullbright)); p.setProperty("dynamicLights", Boolean.toString(dynamicLights));
            p.setProperty("showDevice", Boolean.toString(showDevice)); p.setProperty("showTimings", Boolean.toString(showTimings));
            p.setProperty("showCounters", Boolean.toString(showCounters));
            try (var out = Files.newOutputStream(FILE)) { p.store(out, "SiliconeMetal4 Settings"); }
        } catch (Throwable ignored) {}
    }
    public static boolean shouldRenderHud(boolean f3) { return switch (hudMode) { case F3_ONLY -> f3; case ALWAYS_ON -> true; case HIDDEN -> false; }; }
    public static boolean keepLine(String l) {
        if (!showDevice && (l.startsWith("SiliconeMetal4") || l.startsWith("GPU:"))) return false;
        if (!showTimings && (l.contains("Frame Time:") || l.contains("Loop FPS:"))) return false;
        if (!showCounters && (l.contains("Engine:") || l.contains("Draw Calls"))) return false;
        return true;
    }
}
