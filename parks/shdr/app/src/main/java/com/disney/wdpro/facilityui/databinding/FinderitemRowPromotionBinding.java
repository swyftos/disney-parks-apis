package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.FullyExpandedListView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderitemRowPromotionBinding implements ViewBinding {
    private final FullyExpandedListView rootView;

    private FinderitemRowPromotionBinding(FullyExpandedListView fullyExpandedListView) {
        this.rootView = fullyExpandedListView;
    }

    public static FinderitemRowPromotionBinding bind(View view) {
        if (view != null) {
            return new FinderitemRowPromotionBinding((FullyExpandedListView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static FinderitemRowPromotionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowPromotionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_promotion, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FullyExpandedListView getRoot() {
        return this.rootView;
    }
}
