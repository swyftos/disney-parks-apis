package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiDineDateRecyclerItemBinding implements a {
    public final TextView dineReservationDateText;
    public final TextView dineReservationDayText;
    public final LinearLayout reservationDateItemContainer;
    private final LinearLayout rootView;

    private DineUiDineDateRecyclerItemBinding(LinearLayout linearLayout, TextView textView, TextView textView2, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.dineReservationDateText = textView;
        this.dineReservationDayText = textView2;
        this.reservationDateItemContainer = linearLayout2;
    }

    public static DineUiDineDateRecyclerItemBinding bind(View view) {
        int i = R.id.dineReservationDateText;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.dineReservationDayText;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new DineUiDineDateRecyclerItemBinding(linearLayout, textView, textView2, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiDineDateRecyclerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiDineDateRecyclerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_dine_date_recycler_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
