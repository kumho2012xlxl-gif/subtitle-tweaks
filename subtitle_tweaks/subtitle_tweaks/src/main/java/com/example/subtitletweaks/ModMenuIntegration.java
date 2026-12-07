package com.example.subtitletweaks;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.text.Text;

public class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            ConfigBuilder b = ConfigBuilder.create().setParentScreen(parent)
                .setTitle(Text.literal("Subtitle Tweaks")).setSavingRunnable(Config::save);
            ConfigCategory c = b.getOrCreateCategory(Text.literal("General"));
            ConfigEntryBuilder e = b.entryBuilder();
            c.addEntry(e.startIntSlider(Text.literal("투명도 (%)"), Config.opacity, 0, 100).setDefaultValue(100).setSaveConsumer(v -> Config.opacity = v).build());
            c.addEntry(e.startIntSlider(Text.literal("크기 (%)"), Config.scale, 25, 300).setDefaultValue(100).setSaveConsumer(v -> Config.scale = v).build());
            c.addEntry(e.startIntSlider(Text.literal("표시 시간 (% / 바닐라=100)"), Config.duration, 10, 500).setDefaultValue(100).setSaveConsumer(v -> Config.duration = v).build());
            c.addEntry(e.startIntSlider(Text.literal("위치 X"), Config.offsetX, -1000, 1000).setDefaultValue(0).setSaveConsumer(v -> Config.offsetX = v).build());
            c.addEntry(e.startIntSlider(Text.literal("위치 Y"), Config.offsetY, -1000, 1000).setDefaultValue(0).setSaveConsumer(v -> Config.offsetY = v).build());
            c.addEntry(e.startStrList(Text.literal("차단할 소리 ID (앞부분 일치)"), Config.blocked)
                .setDefaultValue(java.util.List.of("block.grass.step")).setSaveConsumer(v -> Config.blocked = new java.util.ArrayList<>(v)).build());
            return b.build();
        };
    }
}
