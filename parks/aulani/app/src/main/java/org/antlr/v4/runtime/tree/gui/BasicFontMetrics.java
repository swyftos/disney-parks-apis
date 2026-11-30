package org.antlr.v4.runtime.tree.gui;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public abstract class BasicFontMetrics {
    public static final int MAX_CHAR = 255;
    protected int maxCharHeight;
    protected int[] widths = new int[256];

    public double getWidth(String str, int i) {
        double width = 0.0d;
        for (char c : str.toCharArray()) {
            width += getWidth(c, i);
        }
        return width;
    }

    public double getWidth(char c, int i) {
        int i2;
        return (c > 255 || (i2 = this.widths[c]) == 0) ? ((double) this.widths[109]) / 1000.0d : (((double) i2) / 1000.0d) * ((double) i);
    }

    public double getLineHeight(int i) {
        return (((double) this.maxCharHeight) / 1000.0d) * ((double) i);
    }
}
