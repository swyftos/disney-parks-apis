package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ToggleButton;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.facilityui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ButtonParkHourFilterBinding implements ViewBinding {
    private final ToggleButton rootView;

    private ButtonParkHourFilterBinding(ToggleButton toggleButton) {
        this.rootView = toggleButton;
    }

    public static ButtonParkHourFilterBinding bind(View view) {
        if (view != null) {
            return new ButtonParkHourFilterBinding((ToggleButton) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ButtonParkHourFilterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ButtonParkHourFilterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.button_park_hour_filter, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ToggleButton getRoot() {
        return this.rootView;
    }
}
