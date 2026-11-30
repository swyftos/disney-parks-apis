package com.disney.wdpro.support.monthview_calendar.model;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Deprecated
public final class DayParams {
    private Drawable drawable;
    private boolean enabled;
    private final int nonSelectedFontStyle;
    private final int selectedFontStyle;
    private int selector;

    public DayParams(int i, int i2, int i3) {
        this.enabled = true;
        this.selector = i;
        this.nonSelectedFontStyle = i2;
        this.selectedFontStyle = i3;
    }

    public DayParams(int i, int i2, int i3, boolean z) {
        this(i, i2, i3);
        this.enabled = z;
    }

    public DayParams(Drawable drawable, int i, int i2) {
        this.enabled = true;
        this.drawable = drawable;
        this.nonSelectedFontStyle = i;
        this.selectedFontStyle = i2;
    }

    public Drawable getDrawable() {
        return this.drawable;
    }

    public int getNonSelectedFontStyle() {
        return this.nonSelectedFontStyle;
    }

    public int getSelectedFontStyle() {
        return this.selectedFontStyle;
    }

    public int getSelector() {
        return this.selector;
    }

    public boolean isEnabled() {
        return this.enabled;
    }
}
