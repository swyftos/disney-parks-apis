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
public final class OppDineReviewDiscountsFaqBinding implements a {
    public final TextView discountWhereIsMyDiscount;
    public final TextView discountWhereIsMyDiscountIcon;
    private final LinearLayout rootView;

    private OppDineReviewDiscountsFaqBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.discountWhereIsMyDiscount = textView;
        this.discountWhereIsMyDiscountIcon = textView2;
    }

    public static OppDineReviewDiscountsFaqBinding bind(View view) {
        int i = R.id.discount_where_is_my_discount;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.discount_where_is_my_discount_icon;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppDineReviewDiscountsFaqBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineReviewDiscountsFaqBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineReviewDiscountsFaqBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_review_discounts_faq, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
