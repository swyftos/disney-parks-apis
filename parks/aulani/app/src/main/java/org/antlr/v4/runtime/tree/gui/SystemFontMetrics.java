package org.antlr.v4.runtime.tree.gui;

import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.font.FontRenderContext;
import java.awt.font.TextLayout;
import java.awt.image.BufferedImage;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class SystemFontMetrics extends BasicFontMetrics {
    protected final Font font;

    public SystemFontMetrics(String str) {
        FontRenderContext fontRenderContext = GraphicsEnvironment.getLocalGraphicsEnvironment().createGraphics(new BufferedImage(40, 40, 6)).getFontRenderContext();
        this.font = new Font(str, 0, 1000);
        double dMax = 0.0d;
        for (int i = 0; i < 255; i++) {
            TextLayout textLayout = new TextLayout(Character.toString((char) i), this.font, fontRenderContext);
            dMax = Math.max(dMax, textLayout.getBounds().getHeight());
            this.widths[i] = (int) textLayout.getAdvance();
        }
        this.maxCharHeight = (int) Math.round(dMax);
    }

    public Font getFont() {
        return this.font;
    }
}
