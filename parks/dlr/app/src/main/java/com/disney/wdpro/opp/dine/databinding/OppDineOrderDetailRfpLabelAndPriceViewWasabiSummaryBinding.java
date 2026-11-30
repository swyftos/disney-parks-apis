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
public final class OppDineOrderDetailRfpLabelAndPriceViewWasabiSummaryBinding implements a {
    public final TextView oppDineLabelAndPriceLabel;
    public final TextView oppDineLabelAndPriceLabelPrice;
    private final LinearLayout rootView;

    private OppDineOrderDetailRfpLabelAndPriceViewWasabiSummaryBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.oppDineLabelAndPriceLabel = textView;
        this.oppDineLabelAndPriceLabelPrice = textView2;
    }

    public static OppDineOrderDetailRfpLabelAndPriceViewWasabiSummaryBinding bind(View view) {
        int i = R.id.opp_dine_label_and_price_label;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_label_and_price_label_price;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppDineOrderDetailRfpLabelAndPriceViewWasabiSummaryBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineOrderDetailRfpLabelAndPriceViewWasabiSummaryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailRfpLabelAndPriceViewWasabiSummaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_rfp_label_and_price_view_wasabi_summary, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
