package org.missilewars.music.mixin;

import org.missilewars.music.MWMusicMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.sound.SoundSystem;

@Mixin(SoundSystem.class)
public class SoundsCheckMixin {
  @Inject(
    method = "reloadSounds()V",
    at = @At(
      value = "INVOKE",
      target = "Lnet/minecraft/client/sound/SoundSystem;stop()V"
    )
  )
  private void checkSounds(CallbackInfo callbackInfo) { MWMusicMod.update(); }
}
