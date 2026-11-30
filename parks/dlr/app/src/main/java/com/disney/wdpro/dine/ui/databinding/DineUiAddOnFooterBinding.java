package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiAddOnFooterBinding implements a {
    private final TextView rootView;

    private DineUiAddOnFooterBinding(TextView textView) {
        this.rootView = textView;
    }

    public static DineUiAddOnFooterBinding bind(View view) {
        if (view != null) {
            return new DineUiAddOnFooterBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static DineUiAddOnFooterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiAddOnFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_add_on_footer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
