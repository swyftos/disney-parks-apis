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
public final class DineUiReservationContactElementRecyclerItemBinding implements a {
    public final TextView bodyTextView;
    private final LinearLayout rootView;
    public final TextView titleTextView;

    private DineUiReservationContactElementRecyclerItemBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.bodyTextView = textView;
        this.titleTextView = textView2;
    }

    public static DineUiReservationContactElementRecyclerItemBinding bind(View view) {
        int i = R.id.bodyTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.titleTextView;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new DineUiReservationContactElementRecyclerItemBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiReservationContactElementRecyclerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiReservationContactElementRecyclerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_reservation_contact_element_recycler_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
