package org.missilewars.music;

import net.minecraft.text.PlainTextContent;
import net.minecraft.text.Style;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;

public final class TextUtil {
  private TextUtil() {}

  public static boolean checkLiteral(PlainTextContent content, String text, Style style, Formatting color) {
    return text.equals(content.string()) && TextColor.fromFormatting(color).equals(style.getColor());
  }
}
