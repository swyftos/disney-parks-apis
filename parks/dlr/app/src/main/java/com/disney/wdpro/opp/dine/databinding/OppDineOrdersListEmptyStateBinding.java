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
public final class OppDineOrdersListEmptyStateBinding implements a {
    public final MobileOrderMyOrdersNewOrderButtonBinding mobileOrderMyOrdersNewOrderButton;
    public final TextView orderListEmptyIconTextView;
    public final TextView orderListEmptyTitleTextView;
    private final LinearLayout rootView;

    private OppDineOrdersListEmptyStateBinding(LinearLayout linearLayout, MobileOrderMyOrdersNewOrderButtonBinding mobileOrderMyOrdersNewOrderButtonBinding, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.mobileOrderMyOrdersNewOrderButton = mobileOrderMyOrdersNewOrderButtonBinding;
        this.orderListEmptyIconTextView = textView;
        this.orderListEmptyTitleTextView = textView2;
    }

    public static OppDineOrdersListEmptyStateBinding bind(View view) {
        int i = R.id.mobile_order_my_orders_new_order_button;
        View viewA = b.a(view, i);
        if (viewA != null) {
            MobileOrderMyOrdersNewOrderButtonBinding mobileOrderMyOrdersNewOrderButtonBindingBind = MobileOrderMyOrdersNewOrderButtonBinding.bind(viewA);
            int i2 = R.id.order_list_empty_icon_text_view;
            TextView textView = (TextView) b.a(view, i2);
            if (textView != null) {
                i2 = R.id.order_list_empty_title_text_view;
                TextView textView2 = (TextView) b.a(view, i2);
                if (textView2 != null) {
                    return new OppDineOrdersListEmptyStateBinding((LinearLayout) view, mobileOrderMyOrdersNewOrderButtonBindingBind, textView, textView2);
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineOrdersListEmptyStateBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrdersListEmptyStateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_orders_list_empty_state, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
