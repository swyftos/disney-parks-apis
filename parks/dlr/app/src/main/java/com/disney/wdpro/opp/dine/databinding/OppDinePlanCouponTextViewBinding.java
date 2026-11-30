package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePlanCouponTextViewBinding implements a {
    private final TextView rootView;

    private OppDinePlanCouponTextViewBinding(TextView textView) {
        this.rootView = textView;
    }

    public static OppDinePlanCouponTextViewBinding bind(View view) {
        if (view != null) {
            return new OppDinePlanCouponTextViewBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDinePlanCouponTextViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanCouponTextViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_coupon_text_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
