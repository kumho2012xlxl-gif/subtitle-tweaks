package com.example.subtitletweaks;

import com.google.gson.*;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.*;
import java.util.*;

public class Config {
    public static int opacity = 100;      // %
    public static int scale = 100;        // %
    public static int offsetX = 0, offsetY = 0;
    public static int duration = 100;     // % of vanilla
    public static List<String> blocked = new ArrayList<>(List.of("block.grass.step"));

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static Path file() { return FabricLoader.getInstance().getConfigDir().resolve("subtitle_tweaks.json"); }

    public static float opacityF() { return opacity / 100f; }
    public static float scaleF() { return scale / 100f; }
    public static double durationF() { return duration / 100.0; }

    public static boolean isBlocked(String path) {
        for (String b : blocked) if (!b.isBlank() && path.startsWith(b.trim())) return true;
        return false;
    }

    public static void load() {
        try {
            if (!Files.exists(file())) { save(); return; }
            JsonObject o = JsonParser.parseString(Files.readString(file())).getAsJsonObject();
            opacity = o.get("opacity").getAsInt(); scale = o.get("scale").getAsInt();
            offsetX = o.get("offsetX").getAsInt(); offsetY = o.get("offsetY").getAsInt();
            duration = o.get("duration").getAsInt();
            blocked = new ArrayList<>();
            o.getAsJsonArray("blocked").forEach(e -> blocked.add(e.getAsString()));
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void save() {
        try {
            JsonObject o = new JsonObject();
            o.addProperty("opacity", opacity); o.addProperty("scale", scale);
            o.addProperty("offsetX", offsetX); o.addProperty("offsetY", offsetY);
            o.addProperty("duration", duration);
            o.add("blocked", GSON.toJsonTree(blocked));
            Files.writeString(file(), GSON.toJson(o));
        } catch (Exception e) { e.printStackTrace(); }
    }
}
