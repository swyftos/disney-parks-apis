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
public final class IncludeNoReservationDataMessageBinding implements a {
    public final View noReservationHorizontalSeparator;
    private final LinearLayout rootView;
    public final TextView ticketsAndPassesReservationPenaltyImg;
    public final TextView txtRubikReservationUnavailable;

    private IncludeNoReservationDataMessageBinding(LinearLayout linearLayout, View view, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.noReservationHorizontalSeparator = view;
        this.ticketsAndPassesReservationPenaltyImg = textView;
        this.txtRubikReservationUnavailable = textView2;
    }

    public static IncludeNoReservationDataMessageBinding bind(View view) {
        int i = R.id.no_reservation_horizontal_separator;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.tickets_and_passes_reservation_penalty_img;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.txt_rubik_reservation_unavailable;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new IncludeNoReservationDataMessageBinding((LinearLayout) view, viewA, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeNoReservationDataMessageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeNoReservationDataMessageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_no_reservation_data_message, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
