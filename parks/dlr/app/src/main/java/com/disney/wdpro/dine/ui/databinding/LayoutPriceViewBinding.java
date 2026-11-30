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
public final class LayoutPriceViewBinding implements a {
    public final TextView centAmount;
    public final TextView dollarAmount;
    private final ConstraintLayout rootView;

    private LayoutPriceViewBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.centAmount = textView;
        this.dollarAmount = textView2;
    }

    public static LayoutPriceViewBinding bind(View view) {
        int i = R.id.centAmount;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.dollarAmount;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new LayoutPriceViewBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutPriceViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutPriceViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_price_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
