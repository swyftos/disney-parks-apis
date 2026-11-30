package com.disney.wdpro.apcommerce.util;

import android.text.TextPaint;
import android.text.style.SuperscriptSpan;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class TopAlignSuperscriptSpan extends SuperscriptSpan {
    private double ratio;

    public TopAlignSuperscriptSpan(double d) {
        this.ratio = d;
    }

    @Override // android.text.style.SuperscriptSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.baselineShift += (int) (((double) textPaint.ascent()) * this.ratio);
    }

    @Override // android.text.style.SuperscriptSpan, android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        textPaint.baselineShift += (int) (((double) textPaint.ascent()) * this.ratio);
    }
}
