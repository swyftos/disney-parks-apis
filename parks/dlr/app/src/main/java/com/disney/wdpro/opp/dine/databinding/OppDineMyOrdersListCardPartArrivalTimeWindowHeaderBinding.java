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
public final class OppDineMyOrdersListCardPartArrivalTimeWindowHeaderBinding implements a {
    public final LinearLayout oppDineArrivalTimeWindowHeaderContainer;
    public final TextView oppDineArrivalTimeWindowHeaderText;
    public final TextView oppDineArrivalTimeWindowText;
    private final LinearLayout rootView;

    private OppDineMyOrdersListCardPartArrivalTimeWindowHeaderBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.oppDineArrivalTimeWindowHeaderContainer = linearLayout2;
        this.oppDineArrivalTimeWindowHeaderText = textView;
        this.oppDineArrivalTimeWindowText = textView2;
    }

    public static OppDineMyOrdersListCardPartArrivalTimeWindowHeaderBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.opp_dine_arrival_time_window_header_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_arrival_time_window_text;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppDineMyOrdersListCardPartArrivalTimeWindowHeaderBinding(linearLayout, linearLayout, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMyOrdersListCardPartArrivalTimeWindowHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMyOrdersListCardPartArrivalTimeWindowHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_my_orders_list_card_part_arrival_time_window_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
