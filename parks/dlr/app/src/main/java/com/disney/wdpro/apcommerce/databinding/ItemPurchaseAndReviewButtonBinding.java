package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.disney.wdpro.apcommerce.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemPurchaseAndReviewButtonBinding implements a {
    private final Button rootView;

    private ItemPurchaseAndReviewButtonBinding(Button button) {
        this.rootView = button;
    }

    public static ItemPurchaseAndReviewButtonBinding bind(View view) {
        if (view != null) {
            return new ItemPurchaseAndReviewButtonBinding((Button) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ItemPurchaseAndReviewButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemPurchaseAndReviewButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_purchase_and_review_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public Button getRoot() {
        return this.rootView;
    }
}
