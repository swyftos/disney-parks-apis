package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOrderDetailCartDividerViewBinding implements a {
    private final LinearLayout rootView;

    private OppDineOrderDetailCartDividerViewBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    public static OppDineOrderDetailCartDividerViewBinding bind(View view) {
        if (view != null) {
            return new OppDineOrderDetailCartDividerViewBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDineOrderDetailCartDividerViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailCartDividerViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_cart_divider_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
