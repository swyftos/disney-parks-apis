package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppReviewFooterPurchaseViewBinding implements a {
    public final View oppReviewPlaceOrderBtn;
    public final TextView oppReviewPlaceOrderText;
    private final ConstraintLayout rootView;

    private OppReviewFooterPurchaseViewBinding(ConstraintLayout constraintLayout, View view, TextView textView) {
        this.rootView = constraintLayout;
        this.oppReviewPlaceOrderBtn = view;
        this.oppReviewPlaceOrderText = textView;
    }

    public static OppReviewFooterPurchaseViewBinding bind(View view) {
        int i = R.id.opp_review_place_order_btn;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.opp_review_place_order_text;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new OppReviewFooterPurchaseViewBinding((ConstraintLayout) view, viewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppReviewFooterPurchaseViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppReviewFooterPurchaseViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_review_footer_purchase_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
