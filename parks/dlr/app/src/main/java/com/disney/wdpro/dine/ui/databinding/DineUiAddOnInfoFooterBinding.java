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
public final class DineUiAddOnInfoFooterBinding implements a {
    public final TextView addOnSubtotal;
    public final TextView addOnSubtotalLabel;
    public final TextView addOnSubtotalPolicy;
    private final ConstraintLayout rootView;

    private DineUiAddOnInfoFooterBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.addOnSubtotal = textView;
        this.addOnSubtotalLabel = textView2;
        this.addOnSubtotalPolicy = textView3;
    }

    public static DineUiAddOnInfoFooterBinding bind(View view) {
        int i = R.id.addOnSubtotal;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.addOnSubtotalLabel;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.addOnSubtotalPolicy;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    return new DineUiAddOnInfoFooterBinding((ConstraintLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiAddOnInfoFooterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiAddOnInfoFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_add_on_info_footer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
