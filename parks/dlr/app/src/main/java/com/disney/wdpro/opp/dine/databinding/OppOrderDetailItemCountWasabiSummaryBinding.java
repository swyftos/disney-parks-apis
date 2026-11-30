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
public final class OppOrderDetailItemCountWasabiSummaryBinding implements a {
    public final LinearLayout oppDineReviewPaymentSubtotalContainer;
    public final TextView oppReviewPaymentSummaryItemCountText;
    public final TextView oppReviewPaymentSummaryTotalAmt;
    private final LinearLayout rootView;

    private OppOrderDetailItemCountWasabiSummaryBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.oppDineReviewPaymentSubtotalContainer = linearLayout2;
        this.oppReviewPaymentSummaryItemCountText = textView;
        this.oppReviewPaymentSummaryTotalAmt = textView2;
    }

    public static OppOrderDetailItemCountWasabiSummaryBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.opp_review_payment_summary_item_count_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_review_payment_summary_total_amt;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppOrderDetailItemCountWasabiSummaryBinding(linearLayout, linearLayout, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppOrderDetailItemCountWasabiSummaryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppOrderDetailItemCountWasabiSummaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_order_detail_item_count_wasabi_summary, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
