package com.disney.wdpro.support.font;

import android.graphics.Typeface;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class DisneyFontCustomString {
    private final int fontStyle;
    private final Typeface fontTypeface;
    private final String text;

    public DisneyFontCustomString(String text, int fontStyle, Typeface fontTypeface) {
        this.text = text;
        this.fontStyle = fontStyle;
        this.fontTypeface = fontTypeface;
    }

    public String getText() {
        return this.text;
    }

    public int getFontStyle() {
        return this.fontStyle;
    }

    public Typeface getFontTypeface() {
        return this.fontTypeface;
    }
}
