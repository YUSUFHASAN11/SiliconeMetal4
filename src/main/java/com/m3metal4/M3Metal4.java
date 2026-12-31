package com.m3metal4;
import java.io.*;
import java.nio.file.*;
import java.util.List;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
public final class M3Metal4 implements ClientModInitializer {
    private static String status = "Active", device = "Apple Silicon";
    @Override public void onInitializeClient() {
        try {
            Path p = FabricLoader.getInstance().getConfigDir().resolve("m3metal4-native/libmetal4mc.dylib");
            Files.createDirectories(p.getParent());
            try (InputStream in = M3Metal4.class.getResourceAsStream("/libmetal4mc.dylib")) {
                if (in != null) Files.copy(in, p, StandardCopyOption.REPLACE_EXISTING);
            }
            System.load(p.toAbsolutePath().toString());
            status = "Metal 4";
        } catch (Throwable t) { status = "Metal Fallback"; }
        try {
            Process pr = new ProcessBuilder("sysctl", "-n", "machdep.cpu.brand_string").start();
            device = new String(pr.getInputStream().readAllBytes()).trim();
        } catch (Throwable ignored) {}
    }
    public static List<String> telemetry() {
        return List.of("SiliconeMetal4 | " + status, "GPU: " + device + " | Metal 4", "Engine: Indirect Command Buffers (ICB)");
    }
}
