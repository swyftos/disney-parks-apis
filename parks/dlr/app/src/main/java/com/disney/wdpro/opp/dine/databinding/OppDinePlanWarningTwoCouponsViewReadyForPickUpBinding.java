package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePlanWarningTwoCouponsViewReadyForPickUpBinding implements a {
    public final TextView oppDinePlanCouponTitle;
    public final LinearLayout oppDinePlanWarningTwoCoupons;
    private final LinearLayout rootView;

    private OppDinePlanWarningTwoCouponsViewReadyForPickUpBinding(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.oppDinePlanCouponTitle = textView;
        this.oppDinePlanWarningTwoCoupons = linearLayout2;
    }

    public static OppDinePlanWarningTwoCouponsViewReadyForPickUpBinding bind(View view) {
        int i = R.id.opp_dine_plan_coupon_title;
        TextView textView = (TextView) b.a(view, i);
        if (textView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new OppDinePlanWarningTwoCouponsViewReadyForPickUpBinding(linearLayout, textView, linearLayout);
    }

    public static OppDinePlanWarningTwoCouponsViewReadyForPickUpBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanWarningTwoCouponsViewReadyForPickUpBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_warning_two_coupons_view_ready_for_pick_up, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
