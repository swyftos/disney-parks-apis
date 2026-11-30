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
public final class OppDineOrderDetailCartItemModifierComboTitleViewWasabiSummaryBinding implements a {
    public final TextView oppDineReceiptModifierComboTitle;
    public final LinearLayout oppDineReceiptModifierComboTitleContainer;
    private final LinearLayout rootView;

    private OppDineOrderDetailCartItemModifierComboTitleViewWasabiSummaryBinding(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.oppDineReceiptModifierComboTitle = textView;
        this.oppDineReceiptModifierComboTitleContainer = linearLayout2;
    }

    public static OppDineOrderDetailCartItemModifierComboTitleViewWasabiSummaryBinding bind(View view) {
        int i = R.id.oppDineReceiptModifierComboTitle;
        TextView textView = (TextView) b.a(view, i);
        if (textView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new OppDineOrderDetailCartItemModifierComboTitleViewWasabiSummaryBinding(linearLayout, textView, linearLayout);
    }

    public static OppDineOrderDetailCartItemModifierComboTitleViewWasabiSummaryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailCartItemModifierComboTitleViewWasabiSummaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_cart_item_modifier_combo_title_view_wasabi_summary, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
