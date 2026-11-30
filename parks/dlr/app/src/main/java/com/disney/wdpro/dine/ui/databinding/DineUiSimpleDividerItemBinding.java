package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dine.ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiSimpleDividerItemBinding implements a {
    private final View rootView;

    private DineUiSimpleDividerItemBinding(View view) {
        this.rootView = view;
    }

    public static DineUiSimpleDividerItemBinding bind(View view) {
        if (view != null) {
            return new DineUiSimpleDividerItemBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    public static DineUiSimpleDividerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public View getRoot() {
        return this.rootView;
    }

    public static DineUiSimpleDividerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_simple_divider_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
