package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppReviewCartProductItemBinding implements a {
    private final LinearLayout rootView;

    private OppReviewCartProductItemBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    public static OppReviewCartProductItemBinding bind(View view) {
        if (view != null) {
            return new OppReviewCartProductItemBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppReviewCartProductItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppReviewCartProductItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_review_cart_product_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
