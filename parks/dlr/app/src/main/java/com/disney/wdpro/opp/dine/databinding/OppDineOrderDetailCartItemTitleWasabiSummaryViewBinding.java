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
public final class OppDineOrderDetailCartItemTitleWasabiSummaryViewBinding implements a {
    public final LinearLayout containerCartItemTitle;
    public final TextView oppReviewCartItemPrice;
    public final TextView oppReviewCartItemTitle;
    private final LinearLayout rootView;

    private OppDineOrderDetailCartItemTitleWasabiSummaryViewBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.containerCartItemTitle = linearLayout2;
        this.oppReviewCartItemPrice = textView;
        this.oppReviewCartItemTitle = textView2;
    }

    public static OppDineOrderDetailCartItemTitleWasabiSummaryViewBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.opp_review_cart_item_price;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_review_cart_item_title;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppDineOrderDetailCartItemTitleWasabiSummaryViewBinding(linearLayout, linearLayout, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineOrderDetailCartItemTitleWasabiSummaryViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailCartItemTitleWasabiSummaryViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_cart_item_title_wasabi_summary_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
