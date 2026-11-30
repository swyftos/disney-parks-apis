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
public final class FooterScanngoDiscountFaqBinding implements a {
    private final ConstraintLayout rootView;
    public final TextView scanngoDiscountFaqCta;
    public final TextView scanngoDiscountsFaqIcon;

    private FooterScanngoDiscountFaqBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.scanngoDiscountFaqCta = textView;
        this.scanngoDiscountsFaqIcon = textView2;
    }

    public static FooterScanngoDiscountFaqBinding bind(View view) {
        int i = R.id.scanngo_discount_faq_cta;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.scanngo_discounts_faq_icon;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new FooterScanngoDiscountFaqBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FooterScanngoDiscountFaqBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FooterScanngoDiscountFaqBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.footer_scanngo_discount_faq, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
