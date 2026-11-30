package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.view.DineSearchStepperNumberPicker;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiBinderStepperPickerViewBinding implements a {
    private final DineSearchStepperNumberPicker rootView;

    private DineUiBinderStepperPickerViewBinding(DineSearchStepperNumberPicker dineSearchStepperNumberPicker) {
        this.rootView = dineSearchStepperNumberPicker;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static DineUiBinderStepperPickerViewBinding bind(View view) {
        if (view != 0) {
            return new DineUiBinderStepperPickerViewBinding((DineSearchStepperNumberPicker) view);
        }
        throw new NullPointerException("rootView");
    }

    public static DineUiBinderStepperPickerViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiBinderStepperPickerViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_binder_stepper_picker_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public DineSearchStepperNumberPicker getRoot() {
        return this.rootView;
    }
}
