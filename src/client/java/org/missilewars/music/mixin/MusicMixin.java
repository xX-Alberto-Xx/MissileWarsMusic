package org.missilewars.music.mixin;

import org.missilewars.music.MWMusicMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import net.minecraft.client.sound.MusicTracker;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.TickableSoundInstance;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;

@Mixin(MusicTracker.class)
public class MusicMixin {
  @Redirect(
    method = "play(Lnet/minecraft/client/sound/MusicInstance;)V",
    at = @At(
      value = "INVOKE",
      target = "Lnet/minecraft/client/sound/PositionedSoundInstance;music(Lnet/minecraft/sound/SoundEvent;F)Lnet/minecraft/client/sound/PositionedSoundInstance;"
    )
  )
  private PositionedSoundInstance createMusic(SoundEvent sound, float volume) {
    return new LowerablePositionedSoundInstance(sound, volume);
  }

  @Unique
  private static class LowerablePositionedSoundInstance extends PositionedSoundInstance implements TickableSoundInstance {
    private static final float LOW_VOLUME = 0.2f;

    private LowerablePositionedSoundInstance(SoundEvent sound, float volume) {
      super(
        sound.id(), SoundCategory.MUSIC, volume, 1, SoundInstance.createRandom(), false, 0,
        SoundInstance.AttenuationType.NONE, 0, 0, 0, true
      );
    }

    @Override public boolean isDone() { return false; }
    @Override public void tick() {}
    @Override public float getVolume() { return super.getVolume() * (MWMusicMod.lowVolume ? LOW_VOLUME : 1); }
  }
}
