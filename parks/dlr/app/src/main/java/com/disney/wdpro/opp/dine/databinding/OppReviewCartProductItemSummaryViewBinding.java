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
public final class OppReviewCartProductItemSummaryViewBinding implements a {
    public final View bottomLine;
    public final LinearLayout oppDineReviewCartSummaryContainer;
    public final TextView oppReviewCartItemQuantity;
    public final TextView oppReviewCartItemTotalPrice;
    private final LinearLayout rootView;

    private OppReviewCartProductItemSummaryViewBinding(LinearLayout linearLayout, View view, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.bottomLine = view;
        this.oppDineReviewCartSummaryContainer = linearLayout2;
        this.oppReviewCartItemQuantity = textView;
        this.oppReviewCartItemTotalPrice = textView2;
    }

    public static OppReviewCartProductItemSummaryViewBinding bind(View view) {
        int i = R.id.bottomLine;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.opp_dine_review_cart_summary_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.opp_review_cart_item_quantity;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.opp_review_cart_item_total_price;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        return new OppReviewCartProductItemSummaryViewBinding((LinearLayout) view, viewA, linearLayout, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppReviewCartProductItemSummaryViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppReviewCartProductItemSummaryViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_review_cart_product_item_summary_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
