package com.disney.wdpro.commercecheckout.ui.utils;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class FontSpan extends MetricAffectingSpan {
    private Typeface font;

    public FontSpan(Typeface typeface) {
        this.font = typeface;
    }

    private void update(TextPaint textPaint) {
        textPaint.setTypeface(Typeface.create(this.font, textPaint.getTypeface().getStyle()));
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        update(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        update(textPaint);
    }
}
