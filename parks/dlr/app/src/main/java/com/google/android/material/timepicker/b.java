package com.google.android.material.timepicker;

import android.text.InputFilter;
import android.text.Spanned;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
class b implements InputFilter {
    private int a;

    public b(int i) {
        this.a = i;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        try {
            StringBuilder sb = new StringBuilder(spanned);
            sb.replace(i3, i4, charSequence.subSequence(i, i2).toString());
            if (Integer.parseInt(sb.toString()) <= this.a) {
                return null;
            }
            return ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        } catch (NumberFormatException unused) {
            return ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
    }
}
