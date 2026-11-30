package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePlanCartIncludedWithMealHeaderOrderDetailViewWasabiSummaryBinding implements a {
    private final TextView rootView;

    private OppDinePlanCartIncludedWithMealHeaderOrderDetailViewWasabiSummaryBinding(TextView textView) {
        this.rootView = textView;
    }

    public static OppDinePlanCartIncludedWithMealHeaderOrderDetailViewWasabiSummaryBinding bind(View view) {
        if (view != null) {
            return new OppDinePlanCartIncludedWithMealHeaderOrderDetailViewWasabiSummaryBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDinePlanCartIncludedWithMealHeaderOrderDetailViewWasabiSummaryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanCartIncludedWithMealHeaderOrderDetailViewWasabiSummaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_cart_included_with_meal_header_order_detail_view_wasabi_summary, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
