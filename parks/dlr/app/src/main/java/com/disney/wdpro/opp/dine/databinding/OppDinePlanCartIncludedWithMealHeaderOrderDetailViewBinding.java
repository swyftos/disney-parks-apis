package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePlanCartIncludedWithMealHeaderOrderDetailViewBinding implements a {
    private final TextView rootView;

    private OppDinePlanCartIncludedWithMealHeaderOrderDetailViewBinding(TextView textView) {
        this.rootView = textView;
    }

    public static OppDinePlanCartIncludedWithMealHeaderOrderDetailViewBinding bind(View view) {
        if (view != null) {
            return new OppDinePlanCartIncludedWithMealHeaderOrderDetailViewBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDinePlanCartIncludedWithMealHeaderOrderDetailViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanCartIncludedWithMealHeaderOrderDetailViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_cart_included_with_meal_header_order_detail_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
