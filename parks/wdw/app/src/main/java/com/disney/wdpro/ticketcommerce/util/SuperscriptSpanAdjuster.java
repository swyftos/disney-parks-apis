package com.disney.wdpro.ticketcommerce.util;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes28.dex */
public class SuperscriptSpanAdjuster extends MetricAffectingSpan {
    private double ratio;

    public SuperscriptSpanAdjuster(double d) {
        this.ratio = d;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.baselineShift += (int) (((double) textPaint.ascent()) * this.ratio);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        textPaint.baselineShift += (int) (((double) textPaint.ascent()) * this.ratio);
    }
}
