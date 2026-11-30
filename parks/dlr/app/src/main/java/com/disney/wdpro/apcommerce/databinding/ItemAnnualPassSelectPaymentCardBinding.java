package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.support.views.flipcard.FlippableView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemAnnualPassSelectPaymentCardBinding implements a {
    public final FlippableView customCardView;
    private final FrameLayout rootView;

    private ItemAnnualPassSelectPaymentCardBinding(FrameLayout frameLayout, FlippableView flippableView) {
        this.rootView = frameLayout;
        this.customCardView = flippableView;
    }

    public static ItemAnnualPassSelectPaymentCardBinding bind(View view) {
        int i = R.id.custom_card_view;
        FlippableView flippableViewA = b.a(view, i);
        if (flippableViewA != null) {
            return new ItemAnnualPassSelectPaymentCardBinding((FrameLayout) view, flippableViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemAnnualPassSelectPaymentCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemAnnualPassSelectPaymentCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_annual_pass_select_payment_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
