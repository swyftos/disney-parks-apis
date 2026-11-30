package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOrderDetailCartDividerViewReadyForPickUpBinding implements a {
    private final LinearLayout rootView;

    private OppDineOrderDetailCartDividerViewReadyForPickUpBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    public static OppDineOrderDetailCartDividerViewReadyForPickUpBinding bind(View view) {
        if (view != null) {
            return new OppDineOrderDetailCartDividerViewReadyForPickUpBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDineOrderDetailCartDividerViewReadyForPickUpBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailCartDividerViewReadyForPickUpBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_cart_divider_view_ready_for_pick_up, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
