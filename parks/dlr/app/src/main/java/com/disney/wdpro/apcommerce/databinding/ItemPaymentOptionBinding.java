package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.apcommerce.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemPaymentOptionBinding implements a {
    private final LinearLayout rootView;

    private ItemPaymentOptionBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    public static ItemPaymentOptionBinding bind(View view) {
        if (view != null) {
            return new ItemPaymentOptionBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ItemPaymentOptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemPaymentOptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_payment_option, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
