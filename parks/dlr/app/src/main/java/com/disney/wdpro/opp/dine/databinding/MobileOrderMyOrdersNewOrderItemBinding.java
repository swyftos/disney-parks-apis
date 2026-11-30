package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderMyOrdersNewOrderItemBinding implements a {
    public final MobileOrderMyOrdersNewOrderButtonBinding newOrderButtonLayout;
    private final ConstraintLayout rootView;

    private MobileOrderMyOrdersNewOrderItemBinding(ConstraintLayout constraintLayout, MobileOrderMyOrdersNewOrderButtonBinding mobileOrderMyOrdersNewOrderButtonBinding) {
        this.rootView = constraintLayout;
        this.newOrderButtonLayout = mobileOrderMyOrdersNewOrderButtonBinding;
    }

    public static MobileOrderMyOrdersNewOrderItemBinding bind(View view) {
        int i = R.id.new_order_button_layout;
        View viewA = b.a(view, i);
        if (viewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new MobileOrderMyOrdersNewOrderItemBinding((ConstraintLayout) view, MobileOrderMyOrdersNewOrderButtonBinding.bind(viewA));
    }

    public static MobileOrderMyOrdersNewOrderItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MobileOrderMyOrdersNewOrderItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mobile_order_my_orders_new_order_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
