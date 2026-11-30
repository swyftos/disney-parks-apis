package com.disney.wdpro.support.sticky_header;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DimensionCalculator {
    private DimensionCalculator() {
    }

    public static Rect getMargins(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return getMarginRect((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new Rect();
    }

    private static Rect getMarginRect(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
    }
}
