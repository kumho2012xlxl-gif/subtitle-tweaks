package com.example.subtitletweaks;

import net.fabricmc.api.ClientModInitializer;

public class SubtitleTweaksClient implements ClientModInitializer {
    @Override public void onInitializeClient() { Config.load(); }
}
