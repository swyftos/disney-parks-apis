package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.view.DineAddOnStepper;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiAddOnSelectionSingleOptionItemViewBinding implements a {
    private final DineAddOnStepper rootView;

    private DineUiAddOnSelectionSingleOptionItemViewBinding(DineAddOnStepper dineAddOnStepper) {
        this.rootView = dineAddOnStepper;
    }

    public static DineUiAddOnSelectionSingleOptionItemViewBinding bind(View view) {
        if (view != null) {
            return new DineUiAddOnSelectionSingleOptionItemViewBinding((DineAddOnStepper) view);
        }
        throw new NullPointerException("rootView");
    }

    public static DineUiAddOnSelectionSingleOptionItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiAddOnSelectionSingleOptionItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_add_on_selection_single_option_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public DineAddOnStepper getRoot() {
        return this.rootView;
    }
}
