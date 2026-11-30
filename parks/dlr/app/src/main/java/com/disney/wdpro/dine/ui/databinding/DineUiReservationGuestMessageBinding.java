package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiReservationGuestMessageBinding implements a {
    public final TextView ivDineInterrogationMark;
    private final RelativeLayout rootView;
    public final TextView tvDineReservationDetailsGuestMsg;
    public final TextView tvDineTryingToMakeAChange;

    private DineUiReservationGuestMessageBinding(RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = relativeLayout;
        this.ivDineInterrogationMark = textView;
        this.tvDineReservationDetailsGuestMsg = textView2;
        this.tvDineTryingToMakeAChange = textView3;
    }

    public static DineUiReservationGuestMessageBinding bind(View view) {
        int i = R.id.iv_dine_interrogation_mark;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.tv_dine_reservation_details_guest_msg;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.tv_dine_trying_to_make_a_change;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    return new DineUiReservationGuestMessageBinding((RelativeLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiReservationGuestMessageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiReservationGuestMessageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_reservation_guest_message, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
