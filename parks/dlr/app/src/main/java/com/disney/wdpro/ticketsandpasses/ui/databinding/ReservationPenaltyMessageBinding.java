package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ReservationPenaltyMessageBinding implements a {
    private final LinearLayout rootView;
    public final TextView ticketAndPassesReservationPenaltyMessageTxt;
    public final TextView ticketsAndPassesReservationPenaltyImg;

    private ReservationPenaltyMessageBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.ticketAndPassesReservationPenaltyMessageTxt = textView;
        this.ticketsAndPassesReservationPenaltyImg = textView2;
    }

    public static ReservationPenaltyMessageBinding bind(View view) {
        int i = R.id.ticket_and_passes_reservation_penalty_message_txt;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.tickets_and_passes_reservation_penalty_img;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new ReservationPenaltyMessageBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ReservationPenaltyMessageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ReservationPenaltyMessageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.reservation_penalty_message, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
