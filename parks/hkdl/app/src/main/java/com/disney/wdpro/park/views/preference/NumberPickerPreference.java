package com.disney.wdpro.park.views.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.preference.DialogPreference;
import j70.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class NumberPickerPreference extends DialogPreference {
    private int currentValue;

    public NumberPickerPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.currentValue = 7;
        P0(i.numberpicker_dialog);
        S0(R.string.ok);
        Q0(R.string.cancel);
        O0((Drawable) null);
    }

    protected Object W(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInteger(i, 7));
    }

    protected void b0(Object obj) {
        if (obj == null) {
            this.currentValue = w(7);
            return;
        }
        int iIntValue = ((Integer) obj).intValue();
        this.currentValue = iIntValue;
        g0(iIntValue);
    }
}
