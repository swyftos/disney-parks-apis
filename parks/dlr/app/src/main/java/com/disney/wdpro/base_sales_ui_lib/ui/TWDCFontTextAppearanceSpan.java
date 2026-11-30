package com.disney.wdpro.base_sales_ui_lib.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.os.Parcel;
import android.text.TextPaint;
import android.text.style.TextAppearanceSpan;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class TWDCFontTextAppearanceSpan extends TextAppearanceSpan {
    private static final float TEXT_SKEW_X = -0.25f;

    public TWDCFontTextAppearanceSpan(Context context, int i) {
        super(context, i);
    }

    @Override // android.text.style.TextAppearanceSpan, android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        Typeface typefaceDefaultFromStyle;
        String family = getFamily();
        int textStyle = getTextStyle();
        if (family != null || textStyle != 0) {
            Typeface typeface = textPaint.getTypeface();
            int style = textStyle | (typeface != null ? typeface.getStyle() : 0);
            if (family == null) {
                typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(style) : Typeface.create(typeface, style);
            } else if ("serif".equalsIgnoreCase(family)) {
                typefaceDefaultFromStyle = Typeface.SERIF;
            } else if ("sans".equalsIgnoreCase(family)) {
                typefaceDefaultFromStyle = Typeface.SANS_SERIF;
            } else {
                typefaceDefaultFromStyle = "monospace".equalsIgnoreCase(family) ? Typeface.MONOSPACE : Typeface.create(family, style);
            }
            int i = style & (~typefaceDefaultFromStyle.getStyle());
            if ((i & 1) != 0) {
                textPaint.setFakeBoldText(true);
            }
            if ((i & 2) != 0) {
                textPaint.setTextSkewX(TEXT_SKEW_X);
            }
            textPaint.setTypeface(typefaceDefaultFromStyle);
        }
        int textSize = getTextSize();
        if (textSize > 0) {
            textPaint.setTextSize(textSize);
        }
    }

    public TWDCFontTextAppearanceSpan(Context context, int i, int i2) {
        super(context, i, i2);
    }

    public TWDCFontTextAppearanceSpan(String str, int i, int i2, ColorStateList colorStateList, ColorStateList colorStateList2) {
        super(str, i, i2, colorStateList, colorStateList2);
    }

    public TWDCFontTextAppearanceSpan(Parcel parcel) {
        super(parcel);
    }
}
