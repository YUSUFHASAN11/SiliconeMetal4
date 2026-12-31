package com.m3metal4.config;
import com.m3metal4.M3Metal4;
import java.util.*;
public final class M3Metal4HudHelper {
    public static List<String> getLines(boolean f3) {
        if (!M3Metal4Config.shouldRenderHud(f3)) return List.of();
        List<String> out = new ArrayList<>();
        for (String line : M3Metal4.telemetry()) if (M3Metal4Config.keepLine(line)) out.add(line);
        if (f3) out.add("Configure panel: Mods -> SiliconeMetal4 -> HUD & Telemetry");
        return out;
    }
}
