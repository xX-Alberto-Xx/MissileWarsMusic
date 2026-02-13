package org.missilewars.music;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.function.TriFunction;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.client.sound.WeightedSoundSet;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.MusicSound;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class MWMusicMod implements ClientModInitializer {
  private static final String MOD_ID = "mwmusic";
  private static final Map<SoundEvent, Boolean> AVAILABLE = new HashMap<>();
  public static final SoundEvent START = register("start", Registry::register);
  public static final MusicSound INGAME = new MusicSound(register("ingame", Registry::registerReference), 0, 0, true);
  public static final SoundEvent WIN = register("win", Registry::register);
  public static final SoundEvent END = register("end", Registry::register);
  public static boolean lowVolume = false;

  @Override
  public void onInitializeClient() {}

  public static boolean isAvailable(SoundEvent sound) { return AVAILABLE.get(sound); }

  public static void update() {
    SoundManager manager = MinecraftClient.getInstance().getSoundManager();

    AVAILABLE.replaceAll((sound, oldValue) -> {
      WeightedSoundSet soundSet = manager.get(sound.id());
      return soundSet != null && soundSet.getWeight() > 0;
    });
  }

  private static <T> T register(
    String name, TriFunction<Registry<SoundEvent>, Identifier, SoundEvent, T> registerFunc
  ) {
    Identifier id = Identifier.of(MOD_ID, name);
    SoundEvent sound = SoundEvent.of(id);
    AVAILABLE.put(sound, false);
    return registerFunc.apply(Registries.SOUND_EVENT, id, sound);
  }
}
