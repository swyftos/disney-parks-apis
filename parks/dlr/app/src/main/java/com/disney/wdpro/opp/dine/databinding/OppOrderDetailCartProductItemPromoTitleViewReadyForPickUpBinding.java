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
public final class OppOrderDetailCartProductItemPromoTitleViewReadyForPickUpBinding implements a {
    public final LinearLayout containerCartItemTitle;
    public final TextView oppReviewCartItemPromoTitle;
    public final TextView oppReviewCartItemPromoValue;
    private final LinearLayout rootView;

    private OppOrderDetailCartProductItemPromoTitleViewReadyForPickUpBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.containerCartItemTitle = linearLayout2;
        this.oppReviewCartItemPromoTitle = textView;
        this.oppReviewCartItemPromoValue = textView2;
    }

    public static OppOrderDetailCartProductItemPromoTitleViewReadyForPickUpBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.opp_review_cart_item_promo_title;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_review_cart_item_promo_value;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppOrderDetailCartProductItemPromoTitleViewReadyForPickUpBinding(linearLayout, linearLayout, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppOrderDetailCartProductItemPromoTitleViewReadyForPickUpBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppOrderDetailCartProductItemPromoTitleViewReadyForPickUpBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_order_detail_cart_product_item_promo_title_view_ready_for_pick_up, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
