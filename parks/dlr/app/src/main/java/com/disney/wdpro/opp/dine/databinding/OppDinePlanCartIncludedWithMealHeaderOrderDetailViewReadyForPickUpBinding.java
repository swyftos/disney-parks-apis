package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePlanCartIncludedWithMealHeaderOrderDetailViewReadyForPickUpBinding implements a {
    private final TextView rootView;

    private OppDinePlanCartIncludedWithMealHeaderOrderDetailViewReadyForPickUpBinding(TextView textView) {
        this.rootView = textView;
    }

    public static OppDinePlanCartIncludedWithMealHeaderOrderDetailViewReadyForPickUpBinding bind(View view) {
        if (view != null) {
            return new OppDinePlanCartIncludedWithMealHeaderOrderDetailViewReadyForPickUpBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDinePlanCartIncludedWithMealHeaderOrderDetailViewReadyForPickUpBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanCartIncludedWithMealHeaderOrderDetailViewReadyForPickUpBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_cart_included_with_meal_header_order_detail_view_ready_for_pick_up, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
