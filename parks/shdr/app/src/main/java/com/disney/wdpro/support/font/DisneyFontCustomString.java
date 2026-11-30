package com.disney.wdpro.support.font;

import android.graphics.Typeface;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class DisneyFontCustomString {
    private final int fontStyle;
    private final Typeface fontTypeface;
    private final String text;

    public DisneyFontCustomString(String str, int i, Typeface typeface) {
        this.text = str;
        this.fontStyle = i;
        this.fontTypeface = typeface;
    }

    public int getFontStyle() {
        return this.fontStyle;
    }

    public Typeface getFontTypeface() {
        return this.fontTypeface;
    }

    public String getText() {
        return this.text;
    }
}
