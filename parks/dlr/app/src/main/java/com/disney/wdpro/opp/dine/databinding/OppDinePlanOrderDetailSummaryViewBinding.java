package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.widget.DinePlanCouponsView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePlanOrderDetailSummaryViewBinding implements a {
    public final DinePlanCouponsView oppDineReviewSummaryCoupons;
    private final LinearLayout rootView;

    private OppDinePlanOrderDetailSummaryViewBinding(LinearLayout linearLayout, DinePlanCouponsView dinePlanCouponsView) {
        this.rootView = linearLayout;
        this.oppDineReviewSummaryCoupons = dinePlanCouponsView;
    }

    public static OppDinePlanOrderDetailSummaryViewBinding bind(View view) {
        int i = R.id.opp_dine_review_summary_coupons;
        DinePlanCouponsView dinePlanCouponsViewA = b.a(view, i);
        if (dinePlanCouponsViewA != null) {
            return new OppDinePlanOrderDetailSummaryViewBinding((LinearLayout) view, dinePlanCouponsViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDinePlanOrderDetailSummaryViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanOrderDetailSummaryViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_order_detail_summary_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
