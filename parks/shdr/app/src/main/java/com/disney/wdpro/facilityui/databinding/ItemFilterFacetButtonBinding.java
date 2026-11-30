package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.CheckableButton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ItemFilterFacetButtonBinding implements ViewBinding {
    private final CheckableButton rootView;

    private ItemFilterFacetButtonBinding(CheckableButton checkableButton) {
        this.rootView = checkableButton;
    }

    public static ItemFilterFacetButtonBinding bind(View view) {
        if (view != null) {
            return new ItemFilterFacetButtonBinding((CheckableButton) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ItemFilterFacetButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemFilterFacetButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_filter_facet_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public CheckableButton getRoot() {
        return this.rootView;
    }
}
