package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOrderDetailCartItemModifierComboTitleViewReadyForPickUpBinding implements a {
    public final TextView oppDineReceiptModifierComboTitle;
    public final LinearLayout oppDineReceiptModifierComboTitleContainer;
    private final LinearLayout rootView;

    private OppDineOrderDetailCartItemModifierComboTitleViewReadyForPickUpBinding(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.oppDineReceiptModifierComboTitle = textView;
        this.oppDineReceiptModifierComboTitleContainer = linearLayout2;
    }

    public static OppDineOrderDetailCartItemModifierComboTitleViewReadyForPickUpBinding bind(View view) {
        int i = R.id.oppDineReceiptModifierComboTitle;
        TextView textView = (TextView) b.a(view, i);
        if (textView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new OppDineOrderDetailCartItemModifierComboTitleViewReadyForPickUpBinding(linearLayout, textView, linearLayout);
    }

    public static OppDineOrderDetailCartItemModifierComboTitleViewReadyForPickUpBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailCartItemModifierComboTitleViewReadyForPickUpBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_cart_item_modifier_combo_title_view_ready_for_pick_up, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
