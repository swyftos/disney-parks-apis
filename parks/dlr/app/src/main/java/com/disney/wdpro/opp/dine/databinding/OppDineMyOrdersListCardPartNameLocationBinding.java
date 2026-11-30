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
public final class OppDineMyOrdersListCardPartNameLocationBinding implements a {
    public final TextView oppDineMyOrdersLocation;
    public final TextView oppDineMyOrdersName;
    private final LinearLayout rootView;

    private OppDineMyOrdersListCardPartNameLocationBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.oppDineMyOrdersLocation = textView;
        this.oppDineMyOrdersName = textView2;
    }

    public static OppDineMyOrdersListCardPartNameLocationBinding bind(View view) {
        int i = R.id.opp_dine_my_orders_location;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_my_orders_name;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppDineMyOrdersListCardPartNameLocationBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMyOrdersListCardPartNameLocationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMyOrdersListCardPartNameLocationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_my_orders_list_card_part_name_location, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
