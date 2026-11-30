package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.view.DineAddOnStepper;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiAddOnSelectionMultiOptionItemViewBinding implements a {
    private final DineAddOnStepper rootView;

    private DineUiAddOnSelectionMultiOptionItemViewBinding(DineAddOnStepper dineAddOnStepper) {
        this.rootView = dineAddOnStepper;
    }

    public static DineUiAddOnSelectionMultiOptionItemViewBinding bind(View view) {
        if (view != null) {
            return new DineUiAddOnSelectionMultiOptionItemViewBinding((DineAddOnStepper) view);
        }
        throw new NullPointerException("rootView");
    }

    public static DineUiAddOnSelectionMultiOptionItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiAddOnSelectionMultiOptionItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_add_on_selection_multi_option_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public DineAddOnStepper getRoot() {
        return this.rootView;
    }
}
