package com.disney.wdpro.smed_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.smed_ui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ItemLuckyHistoryCurrentBinding implements ViewBinding {
    private final LinearLayout rootView;

    private ItemLuckyHistoryCurrentBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    public static ItemLuckyHistoryCurrentBinding bind(View view) {
        if (view != null) {
            return new ItemLuckyHistoryCurrentBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ItemLuckyHistoryCurrentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemLuckyHistoryCurrentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_lucky_history_current, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
