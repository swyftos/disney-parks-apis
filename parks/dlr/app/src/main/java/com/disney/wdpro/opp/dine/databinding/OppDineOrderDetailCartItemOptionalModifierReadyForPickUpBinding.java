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
public final class OppDineOrderDetailCartItemOptionalModifierReadyForPickUpBinding implements a {
    public final TextView oppDineReceiptDetailText;
    public final TextView oppDineReceiptModifierTitle;
    public final View oppDineReceiptNoPriceLine;
    private final LinearLayout rootView;

    private OppDineOrderDetailCartItemOptionalModifierReadyForPickUpBinding(LinearLayout linearLayout, TextView textView, TextView textView2, View view) {
        this.rootView = linearLayout;
        this.oppDineReceiptDetailText = textView;
        this.oppDineReceiptModifierTitle = textView2;
        this.oppDineReceiptNoPriceLine = view;
    }

    public static OppDineOrderDetailCartItemOptionalModifierReadyForPickUpBinding bind(View view) {
        View viewA;
        int i = R.id.opp_dine_receipt_detail_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_receipt_modifier_title;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null && (viewA = b.a(view, (i = R.id.opp_dine_receipt_no_price_line))) != null) {
                return new OppDineOrderDetailCartItemOptionalModifierReadyForPickUpBinding((LinearLayout) view, textView, textView2, viewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineOrderDetailCartItemOptionalModifierReadyForPickUpBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailCartItemOptionalModifierReadyForPickUpBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_cart_item_optional_modifier_ready_for_pick_up, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
