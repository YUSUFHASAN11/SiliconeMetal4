<p align="center">
  <img src="icon.png" alt="SiliconeMetal4 Icon" width="140" />
</p>

# SiliconeMetal4

> **Status:** Work in progress — this mod is currently under active development.  V 1.0.0 is out now
> **Compatibility:** Minecraft **26.3** (Fabric, Client-Side) • **Apple Silicon M1–M6** *(Advised: **M2–M4**)*

**SiliconeMetal4** brings a native Apple Silicon **Metal & Metal 4** rendering backend, live macOS Quality-of-Service (QoS) CPU core scheduling, a custom **Aqua Blue / Light Green** tabbed Video Settings menu, Built-In Fullbright, and Handheld Dynamic Lights to Minecraft 26.3.

---

## Benchmarks (32-Chunk Render Distance)
Tested on **MacBook Air 13-inch (M3, 2024)** — *Apple M3 (4 Performance + 4 Efficiency CPU Cores, 8/10-Core GPU, Unified Memory, macOS)*:

| Power / Core Profile | Peak FPS (32 Chunks) | Best Use Case |
| :--- | :---: | :--- |
| **Balanced — All 8 Cores (`4P + 4E`)** *(Default / Recommended)* | **2,000+ FPS** | **Everyday play** — cooler thermals, lower battery drain, and highest overall FPS |
| **4 Performance Cores** | **1,244 FPS** | Locking threads to P-cores for maximum scheduling priority |
| **4 Efficiency Cores (Battery Saver)** | **527 FPS** | Best when traveling or playing unplugged without a charger |

---

## Key Features
- **Native Metal & Metal 4 Pipeline:** Hardware-accelerated macOS Metal rendering with Indirect Command Buffers (ICB) and GPU occlusion culling.
- **Live macOS Core & Power Switcher:** Switch between **Balanced (All 8 Cores)**, **4 Performance Cores**, and **4 Efficiency Cores** in real time without restarting.
- **Custom Tabbed Video Settings (`Aqua Blue` & `Light Green / Mint`):** Sodium-inspired settings menu (*General*, *Quality*, *Performance*, *HUD & Telemetry*) with live theme switching.
- **Built-In Fullbright (`OFF` by default):** Instant cave, night, and Nether visibility toggle right in *Options → Video Settings → General* and *Mod Menu*.
- **Handheld Dynamic Lights (`OFF` by default):** Real-time local lighting when holding torches, soul torches, lanterns, glowstone, shroomlights, sea lanterns, campfires, or lava buckets in your **main hand or offhand**.
- **Built-In Silicone Shaders (`OFF` by default):** Lightweight `Silicone Lite` and `Silicone Vibrant` presets *(external OptiFine/Iris shaderpacks are not supported)*.
- **Customizable Bottom-Right Telemetry:** Toggle visibility (`F3 Only`, `Always Visible Mini HUD`, `Hidden`) and individual hardware/engine lines.

---

## Installation & Attribution
1. Install **Fabric Loader** (`26.3`) and **Fabric API**.
2. *(Optional)* Install **Mod Menu** and **YetAnotherConfigLib (YACL)** for the Mod Menu configuration screen.
3. Download `SiliconeMetal4-1.0.0.jar` from [Releases](../../releases) and drop it into your `mods/` folder.

*Built on top of `mcopt` (licensed under Apache License 2.0) with custom `metal4mc` Metal 4 native bridge and `SiliconeMetal4` UI, core-scheduling, and lighting features.*
