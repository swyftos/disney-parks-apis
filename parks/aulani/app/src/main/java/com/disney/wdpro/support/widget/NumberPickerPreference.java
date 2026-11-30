package com.disney.wdpro.support.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.preference.DialogPreference;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.NumberPicker;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class NumberPickerPreference extends DialogPreference {
    private static final int DEFAULT_VALUE = 7;
    private static final int MAX_VALUE = 999;
    private static final int MIN_VALUE = 0;
    private int currentValue;
    private NumberPicker numberPicker;

    public NumberPickerPreference(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.currentValue = 7;
        setPositiveButtonText(R.string.ok);
        setNegativeButtonText(R.string.cancel);
        setDialogIcon((Drawable) null);
    }

    @Override // android.preference.DialogPreference
    protected View onCreateDialogView() {
        View viewInflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(com.disney.wdpro.support.R.layout.numberpicker_dialog, (ViewGroup) null);
        NumberPicker numberPicker = (NumberPicker) viewInflate.findViewById(com.disney.wdpro.support.R.id.number_picker);
        this.numberPicker = numberPicker;
        numberPicker.setMinValue(0);
        this.numberPicker.setMaxValue(MAX_VALUE);
        this.numberPicker.setValue(this.currentValue);
        return viewInflate;
    }

    @Override // android.preference.DialogPreference
    protected void onDialogClosed(boolean positiveResult) {
        if (positiveResult) {
            persistInt(this.numberPicker.getValue());
        }
    }

    @Override // android.preference.Preference
    protected Object onGetDefaultValue(TypedArray typedArray, int index) {
        return Integer.valueOf(typedArray.getInteger(index, 7));
    }

    @Override // android.preference.Preference
    protected void onSetInitialValue(boolean restorePersistedValue, Object defaultValue) {
        if (restorePersistedValue) {
            this.currentValue = getPersistedInt(7);
            return;
        }
        int iIntValue = ((Integer) defaultValue).intValue();
        this.currentValue = iIntValue;
        persistInt(iIntValue);
    }
}
