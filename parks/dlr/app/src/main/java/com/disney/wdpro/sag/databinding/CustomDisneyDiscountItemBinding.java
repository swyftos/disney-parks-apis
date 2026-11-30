package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class CustomDisneyDiscountItemBinding implements a {
    public final TextView itemDiscountName;
    public final TextView itemDiscountPrice;
    private final ConstraintLayout rootView;

    private CustomDisneyDiscountItemBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.itemDiscountName = textView;
        this.itemDiscountPrice = textView2;
    }

    public static CustomDisneyDiscountItemBinding bind(View view) {
        int i = R.id.itemDiscountName;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.itemDiscountPrice;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new CustomDisneyDiscountItemBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CustomDisneyDiscountItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CustomDisneyDiscountItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.custom_disney_discount_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
