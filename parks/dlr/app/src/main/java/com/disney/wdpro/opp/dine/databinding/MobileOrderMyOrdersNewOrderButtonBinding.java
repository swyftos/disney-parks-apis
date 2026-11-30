package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderMyOrdersNewOrderButtonBinding implements a {
    public final TextView oppDineCreateNewOrderCta;
    private final TextView rootView;

    private MobileOrderMyOrdersNewOrderButtonBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.oppDineCreateNewOrderCta = textView2;
    }

    public static MobileOrderMyOrdersNewOrderButtonBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new MobileOrderMyOrdersNewOrderButtonBinding(textView, textView);
    }

    public static MobileOrderMyOrdersNewOrderButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MobileOrderMyOrdersNewOrderButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mobile_order_my_orders_new_order_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
