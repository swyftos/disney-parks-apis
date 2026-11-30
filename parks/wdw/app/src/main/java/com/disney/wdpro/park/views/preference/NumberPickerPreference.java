package com.disney.wdpro.park.views.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.preference.DialogPreference;
import h80.i;

/* JADX INFO: loaded from: classes22.dex */
public class NumberPickerPreference extends DialogPreference {
    private static final int DEFAULT_VALUE = 7;
    public static final int MAX_VALUE = 999;
    public static final int MIN_VALUE = 0;
    private int currentValue;

    public NumberPickerPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.currentValue = DEFAULT_VALUE;
        R0(i.numberpicker_dialog);
        U0(R.string.ok);
        S0(R.string.cancel);
        Q0((Drawable) null);
    }

    protected Object W(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInteger(i, DEFAULT_VALUE));
    }

    protected void b0(Object obj) {
        if (obj == null) {
            this.currentValue = w(DEFAULT_VALUE);
            return;
        }
        int iIntValue = ((Integer) obj).intValue();
        this.currentValue = iIntValue;
        g0(iIntValue);
    }
}
