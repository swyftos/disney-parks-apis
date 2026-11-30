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
public final class OppReviewPaymentPromoTotalDiscountBinding implements a {
    public final TextView oppReviewPaymentPromoTotalDiscount;
    public final TextView oppReviewPaymentPromoTotalDiscountAmt;
    private final LinearLayout rootView;

    private OppReviewPaymentPromoTotalDiscountBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.oppReviewPaymentPromoTotalDiscount = textView;
        this.oppReviewPaymentPromoTotalDiscountAmt = textView2;
    }

    public static OppReviewPaymentPromoTotalDiscountBinding bind(View view) {
        int i = R.id.opp_review_payment_promo_total_discount;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_review_payment_promo_total_discount_amt;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppReviewPaymentPromoTotalDiscountBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppReviewPaymentPromoTotalDiscountBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppReviewPaymentPromoTotalDiscountBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_review_payment_promo_total_discount, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
