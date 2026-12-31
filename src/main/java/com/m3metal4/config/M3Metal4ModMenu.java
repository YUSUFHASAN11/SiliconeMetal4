package com.m3metal4.config;
import com.terraformersmc.modmenu.api.*;
import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.*;
import net.minecraft.network.chat.Component;

public final class M3Metal4ModMenu implements ModMenuApi {
    @Override public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> YetAnotherConfigLib.createBuilder()
                .title(Component.literal("SiliconeMetal4 — Apple Silicon Settings"))
                .category(ConfigCategory.createBuilder().name(Component.literal("CPU & Power"))
                        .option(Option.<AppleSiliconPower.Profile>createBuilder().name(Component.literal("Apple Silicon Core Profile"))
                                .description(OptionDescription.createBuilder().text(Component.literal("Balanced — All 8 Cores (Default — 2,000+ FPS): Cooler, less drain.\n4 Performance Cores: Max P-core priority.\n4 Efficiency Cores: Travel battery saver.")).build())
                                .binding(AppleSiliconPower.Profile.BALANCED, () -> M3Metal4Config.powerProfile, v -> { M3Metal4Config.powerProfile = v; M3Metal4Config.save(); })
                                .controller(o -> EnumControllerBuilder.create(o).enumClass(AppleSiliconPower.Profile.class)).build())
                        .option(Option.<M3Metal4Config.UiTheme>createBuilder().name(Component.literal("Video Settings Theme Color"))
                                .binding(M3Metal4Config.UiTheme.AQUA_BLUE, () -> M3Metal4Config.uiTheme, v -> { M3Metal4Config.uiTheme = v; M3Metal4Config.save(); })
                                .controller(o -> EnumControllerBuilder.create(o).enumClass(M3Metal4Config.UiTheme.class)).build()).build())
                .category(ConfigCategory.createBuilder().name(Component.literal("Shaders & Lighting"))
                        .option(Option.<M3Metal4Config.ShaderPreset>createBuilder().name(Component.literal("Built-In Silicone Shaders"))
                                .binding(M3Metal4Config.ShaderPreset.OFF, () -> M3Metal4Config.shaderPreset, v -> { M3Metal4Config.shaderPreset = v; M3Metal4Config.save(); })
                                .controller(o -> EnumControllerBuilder.create(o).enumClass(M3Metal4Config.ShaderPreset.class)).build())
                        .option(Option.<Boolean>createBuilder().name(Component.literal("Built-In Fullbright"))
                                .binding(false, () -> M3Metal4Config.fullbright, v -> { M3Metal4Config.fullbright = v; M3Metal4Config.save(); })
                                .controller(TickBoxControllerBuilder::create).build())
                        .option(Option.<Boolean>createBuilder().name(Component.literal("Handheld Dynamic Lights (Main Hand & Offhand)"))
                                .binding(false, () -> M3Metal4Config.dynamicLights, v -> { M3Metal4Config.dynamicLights = v; M3Metal4Config.save(); })
                                .controller(TickBoxControllerBuilder::create).build()).build())
                .category(ConfigCategory.createBuilder().name(Component.literal("HUD & Telemetry"))
                        .option(Option.<M3Metal4Config.HudMode>createBuilder().name(Component.literal("Bottom-Right Telemetry Visibility"))
                                .binding(M3Metal4Config.HudMode.F3_ONLY, () -> M3Metal4Config.hudMode, v -> { M3Metal4Config.hudMode = v; M3Metal4Config.save(); })
                                .controller(o -> EnumControllerBuilder.create(o).enumClass(M3Metal4Config.HudMode.class)).build())
                        .option(Option.<Boolean>createBuilder().name(Component.literal("Show GPU & Metal 4 Header"))
                                .binding(true, () -> M3Metal4Config.showDevice, v -> { M3Metal4Config.showDevice = v; M3Metal4Config.save(); })
                                .controller(TickBoxControllerBuilder::create).build())
                        .option(Option.<Boolean>createBuilder().name(Component.literal("Show Engine & ICB Counters"))
                                .binding(true, () -> M3Metal4Config.showCounters, v -> { M3Metal4Config.showCounters = v; M3Metal4Config.save(); })
                                .controller(TickBoxControllerBuilder::create).build()).build())
                .save(M3Metal4Config::save).build().generateScreen(parent);
    }
}
