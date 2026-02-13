package org.missilewars.music.mixin;

import java.util.List;

import org.missilewars.music.MWMusicMod;
import org.missilewars.music.TextUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.PlainTextContent;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Nullables;

import static net.minecraft.util.Formatting.GREEN;
import static net.minecraft.util.Formatting.RED;

@Mixin(InGameHud.class)
public class TitleListenerMixin {
  @Inject(
    method = "setTitle(Lnet/minecraft/text/Text;)V",
    at = @At("TAIL")
  )
  private void onTitle(Text title, CallbackInfo callbackInfo) {
    // Test command: /title @s title {"text":"","extra":[{"text":"Red wins!","color":"red"}]}
    //          and: /title @s title {"text":"","extra":[{"text":"Green wins!","color":"green"}]}

    if (
      !MWMusicMod.isAvailable(MWMusicMod.END) && !MWMusicMod.isAvailable(MWMusicMod.WIN) ||
      title.getContent() != PlainTextContent.EMPTY ||
      !Style.EMPTY.equals(title.getStyle())
    ) return;

    List<Text> siblings = title.getSiblings();
    if (siblings.size() != 1) return;

    Text sibling = siblings.get(0);
    if (!sibling.getSiblings().isEmpty() || !(sibling.getContent() instanceof PlainTextContent content)) return;

    Style siblingStyle = sibling.getStyle();
    if (TextUtil.checkLiteral(content, "Red wins!", siblingStyle, RED) ||
        TextUtil.checkLiteral(content, "Green wins!", siblingStyle, GREEN)) {
      SoundEvent endSound =
        MWMusicMod.isAvailable(MWMusicMod.WIN) && siblingStyle.getColor().equals(TextColor.fromFormatting(
          Nullables.map(MinecraftClient.getInstance().player.getScoreboardTeam(), AbstractTeam::getColor)
        )) ? MWMusicMod.WIN :
        MWMusicMod.isAvailable(MWMusicMod.END) ? MWMusicMod.END :
        null;

      if (endSound != null) {
        MWMusicMod.lowVolume = true;
        MinecraftClient.getInstance().getSoundManager().play(PositionedSoundInstance.music(endSound, 1));
      }
    }
  }
}
