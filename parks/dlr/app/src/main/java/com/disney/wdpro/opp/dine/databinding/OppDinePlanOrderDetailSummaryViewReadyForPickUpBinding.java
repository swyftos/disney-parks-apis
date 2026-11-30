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
public final class OppDinePlanOrderDetailSummaryViewReadyForPickUpBinding implements a {
    public final View divider;
    public final DinePlanCouponsView oppDineReviewSummaryCoupons;
    private final LinearLayout rootView;

    private OppDinePlanOrderDetailSummaryViewReadyForPickUpBinding(LinearLayout linearLayout, View view, DinePlanCouponsView dinePlanCouponsView) {
        this.rootView = linearLayout;
        this.divider = view;
        this.oppDineReviewSummaryCoupons = dinePlanCouponsView;
    }

    public static OppDinePlanOrderDetailSummaryViewReadyForPickUpBinding bind(View view) {
        DinePlanCouponsView dinePlanCouponsViewA;
        int i = R.id.divider;
        View viewA = b.a(view, i);
        if (viewA == null || (dinePlanCouponsViewA = b.a(view, (i = R.id.opp_dine_review_summary_coupons))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new OppDinePlanOrderDetailSummaryViewReadyForPickUpBinding((LinearLayout) view, viewA, dinePlanCouponsViewA);
    }

    public static OppDinePlanOrderDetailSummaryViewReadyForPickUpBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanOrderDetailSummaryViewReadyForPickUpBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_order_detail_summary_view_ready_for_pick_up, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
