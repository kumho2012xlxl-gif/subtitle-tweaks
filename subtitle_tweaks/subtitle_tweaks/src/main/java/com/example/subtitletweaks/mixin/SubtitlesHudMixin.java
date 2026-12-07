package com.example.subtitletweaks.mixin;

import com.example.subtitletweaks.Config;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.SubtitlesHud;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.WeightedSoundSet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SubtitlesHud.class)
public class SubtitlesHudMixin {

    @Inject(method = "onSoundPlayed", at = @At("HEAD"), cancellable = true)
    private void st$block(SoundInstance s, WeightedSoundSet set, float range, CallbackInfo ci) {
        if (Config.isBlocked(s.getId().getPath())) ci.cancel();
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void st$pre(DrawContext c, CallbackInfo ci) {
        var m = c.getMatrices();
        m.push();
        m.translate(Config.offsetX, Config.offsetY, 0);
        m.scale(Config.scaleF(), Config.scaleF(), 1f);
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void st$post(DrawContext c, CallbackInfo ci) {
        c.getMatrices().pop();
    }

    @ModifyConstant(method = "render", constant = @Constant(doubleValue = 3000.0))
    private double st$duration(double v) { return v * Config.durationF(); }

    @ModifyArg(method = "render", index = 4,
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V"))
    private int st$fillAlpha(int color) { return alpha(color); }

    @ModifyArg(method = "render", index = 4,
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIIZ)I"))
    private int st$textAlpha(int color) { return alpha(color); }

    private static int alpha(int argb) {
        int a = Math.max(4, Math.round(((argb >>> 24) & 0xFF) * Config.opacityF()));
        return (a << 24) | (argb & 0xFFFFFF);
    }
}
