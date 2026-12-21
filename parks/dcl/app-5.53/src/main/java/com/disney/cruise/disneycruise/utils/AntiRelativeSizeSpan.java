package com.disney.cruise.disneycruise.utils;

import android.graphics.Rect;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AntiRelativeSizeSpan extends MetricAffectingSpan {
    private final float mProportion;

    public AntiRelativeSizeSpan(float proportion) {
        this.mProportion = proportion;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds) {
        updateAnyState(ds);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint ds) {
        updateAnyState(ds);
    }

    private void updateAnyState(TextPaint ds) {
        Rect rect = new Rect();
        ds.getTextBounds("1A", 0, 2, rect);
        int i = rect.top - rect.bottom;
        ds.setTextSize(ds.getTextSize() * this.mProportion);
        ds.getTextBounds("1A", 0, 2, rect);
        ds.baselineShift += i + (rect.bottom - rect.top);
    }
}
