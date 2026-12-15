package com.cinematicapothic.compat.client;

import com.cinematicapothic.compat.CinematicApothicCompat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;

/** Draws Apothic's Eterna / Quanta / Arcana / Clues on top of Cinematic Interactions' enchanting scene. */
@EventBusSubscriber(modid = CinematicApothicCompat.MODID, value = Dist.CLIENT)
public final class StatOverlay {
    private StatOverlay() {}

    private static final int ETERNA = 0xFF55FF55;
    private static final int QUANTA = 0xFFFF5555;
    private static final int ARCANA = 0xFFAA55FF;
    private static final int PLAIN = 0xFFDDDDDD;

    @SubscribeEvent
    public static void onRender(ScreenEvent.Render.Post event) {
        Screen screen = event.getScreen();
        if (!screen.getClass().getName().equals("dev.dyslexic.cinematic.client.SceneScreen")) {
            return;
        }
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        ApothStats.Snapshot stats = ApothStats.read(player.containerMenu);
        if (stats == null) {
            return;
        }

        GuiGraphics graphics = event.getGuiGraphics();
        Font font = Minecraft.getInstance().font;
        String[] lines = {
                "Eterna  " + format(stats.eterna()),
                "Quanta  " + format(stats.quanta()) + "%",
                "Arcana  " + format(stats.arcana()) + "%",
                "Clues  " + stats.clues(),
                (stats.stable() ? "Stable" : "Unstable") + (stats.treasure() ? "  |  Treasure" : "")
        };
        int[] colors = {ETERNA, QUANTA, ARCANA, PLAIN, PLAIN};

        int width = 0;
        for (String line : lines) {
            width = Math.max(width, font.width(line));
        }
        int x = 10;
        int lineHeight = font.lineHeight + 3;
        int height = lines.length * lineHeight + 6;
        int y = screen.height / 2 - height / 2;

        graphics.fill(x - 5, y - 3, x + width + 5, y + height - 3, 0x88000000);
        for (int i = 0; i < lines.length; i++) {
            graphics.drawString(font, lines[i], x, y + i * lineHeight, colors[i], true);
        }
    }

    private static String format(float value) {
        return value == Math.rint(value) ? Integer.toString((int) value) : String.format("%.1f", value);
    }
}
