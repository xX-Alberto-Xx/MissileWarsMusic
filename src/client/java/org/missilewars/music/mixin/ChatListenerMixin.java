package org.missilewars.music.mixin;

import java.util.List;
import org.missilewars.music.MWMusicMod;
import org.missilewars.music.TextUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.text.PlainTextContent;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextContent;
import net.minecraft.util.Formatting;

import static net.minecraft.util.Formatting.GREEN;
import static net.minecraft.util.Formatting.RED;

@Mixin(ChatHud.class)
public class ChatListenerMixin {
  @Unique
  private SoundInstance startSound;

  @Inject(
    method = "addMessage(Lnet/minecraft/text/Text;)V",
    at = @At("TAIL")
  )
  private void onGameMessage(Text message, CallbackInfo callbackInfo) {
    // Test command: /tellraw @s {"text":"","extra":[{"text":"Starting the game in ","color":"green"},{"text":"10 ","color":"red"},{"text":"seconds","color":"green"}]}
    //          and: /tellraw @s {"text":"The game has started!","color":"green"}
    //          and: /tellraw @s {"text":"Waiting for 2 players to join a team","color":"red"}
    //          and: /tellraw @s {"text":"Waiting for 1 player to join a team","color":"red"}
    TextContent content = message.getContent();

    if (content == PlainTextContent.EMPTY) {
      if (MWMusicMod.isAvailable(MWMusicMod.START) && Style.EMPTY.equals(message.getStyle())) {
        List<Text> siblings = message.getSiblings();

        if (siblings.size() == 3 &&
            checkSibling(siblings.get(0), "Starting the game in ", GREEN) &&
            checkSibling(siblings.get(1), "10 ", RED) &&
            checkSibling(siblings.get(2), "seconds", GREEN)) {
          MWMusicMod.lowVolume = true;
          this.startSound = PositionedSoundInstance.music(MWMusicMod.START, 1);
          MinecraftClient.getInstance().getSoundManager().play(this.startSound);
        }
      }
    } else if (content instanceof PlainTextContent literalContent) {
      Style style = message.getStyle();
      boolean stop =
        TextUtil.checkLiteral(literalContent, "Waiting for 2 players to join a team", style, RED) ||
        TextUtil.checkLiteral(literalContent, "Waiting for 1 player to join a team", style, RED);

      if (TextUtil.checkLiteral(literalContent, "The game has started!", style, GREEN) || stop) {
        if (stop) MinecraftClient.getInstance().getSoundManager().stop(this.startSound);
        this.startSound = null;
        MWMusicMod.lowVolume = false;
      }
    }
  }

  @Unique
  private static boolean checkSibling(Text sibling, String text, Formatting color) {
    return sibling.getSiblings().isEmpty()
        && sibling.getContent() instanceof PlainTextContent content
        && TextUtil.checkLiteral(content, text, sibling.getStyle(), color);
  }
}
