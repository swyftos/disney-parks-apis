package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiAddOnHeaderItemBinding implements a {
    public final TextView addOnHeaderTextView;
    private final LinearLayout rootView;

    private DineUiAddOnHeaderItemBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.addOnHeaderTextView = textView;
    }

    public static DineUiAddOnHeaderItemBinding bind(View view) {
        int i = R.id.addOnHeaderTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new DineUiAddOnHeaderItemBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiAddOnHeaderItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiAddOnHeaderItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_add_on_header_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
