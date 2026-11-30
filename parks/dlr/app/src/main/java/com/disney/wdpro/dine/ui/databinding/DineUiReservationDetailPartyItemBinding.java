package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiReservationDetailPartyItemBinding implements a {
    public final RecyclerView partyRecyclerView;
    public final TextView reservationPartyText;
    private final LinearLayout rootView;
    public final TextView updatePartyButton;

    private DineUiReservationDetailPartyItemBinding(LinearLayout linearLayout, RecyclerView recyclerView, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.partyRecyclerView = recyclerView;
        this.reservationPartyText = textView;
        this.updatePartyButton = textView2;
    }

    public static DineUiReservationDetailPartyItemBinding bind(View view) {
        int i = R.id.partyRecyclerView;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            i = R.id.reservationPartyText;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.updatePartyButton;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new DineUiReservationDetailPartyItemBinding((LinearLayout) view, recyclerViewA, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiReservationDetailPartyItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiReservationDetailPartyItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_reservation_detail_party_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
