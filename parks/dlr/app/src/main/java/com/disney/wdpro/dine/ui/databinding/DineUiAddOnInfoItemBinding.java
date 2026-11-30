package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiAddOnInfoItemBinding implements a {
    public final TextView addOnItemName;
    public final TextView addOnItemPrice;
    private final ConstraintLayout rootView;

    private DineUiAddOnInfoItemBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.addOnItemName = textView;
        this.addOnItemPrice = textView2;
    }

    public static DineUiAddOnInfoItemBinding bind(View view) {
        int i = R.id.addOnItemName;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.addOnItemPrice;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new DineUiAddOnInfoItemBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiAddOnInfoItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiAddOnInfoItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_add_on_info_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
