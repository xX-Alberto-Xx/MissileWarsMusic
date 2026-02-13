package org.missilewars.music.mixin;

import org.missilewars.music.MWMusicMod;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.MusicInstance;
import net.minecraft.sound.MusicSound;
import net.minecraft.world.World;

@Mixin(MinecraftClient.class)
public class WorldCheckMixin {
  @Inject(
    method = "getMusicInstance()Lnet/minecraft/client/sound/MusicInstance;",
    slice = @Slice(
      from = @At(
        value = "INVOKE_ASSIGN",
        target = "Lnet/minecraft/world/World;getBiome(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/registry/entry/RegistryEntry;"
      ),
      to = @At(
        value = "FIELD",
        opcode = Opcodes.GETSTATIC,
        target = "Lnet/minecraft/sound/MusicType;MENU:Lnet/minecraft/sound/MusicSound;"
      )
    ),
    at = @At("RETURN"),
    cancellable = true,
    locals = LocalCapture.CAPTURE_FAILHARD
  )
  private void checkPlayingMissileWars(
    CallbackInfoReturnable<MusicInstance> callbackInfo, MusicSound musicSound, World world
  ) {
    if (MWMusicMod.isAvailable(MWMusicMod.INGAME.sound().value()) &&
        world.getRegistryKey().getValue().toString().equals("minecraft:missilewars_world")) {
      callbackInfo.setReturnValue(new MusicInstance(MWMusicMod.INGAME));
    }
  }

  @Inject(
    method = "setWorld(Lnet/minecraft/client/world/ClientWorld;)V",
    at = @At("HEAD")
  )
  private void onWorldChange(CallbackInfo callbackInfo) { MWMusicMod.lowVolume = false; }
}
