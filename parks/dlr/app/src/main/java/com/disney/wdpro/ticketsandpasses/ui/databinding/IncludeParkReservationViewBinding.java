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
public final class IncludeParkReservationViewBinding implements a {
    public final LinearLayout parkReservationContainer;
    public final TextView parkReservationCtaDescription;
    public final TextView parkReservationCtaIcon;
    public final LinearLayout parkReservationCtaLayout;
    public final TextView parkReservationHeader;
    public final TextView parkReservationNoReservationsMessage;
    private final LinearLayout rootView;

    private IncludeParkReservationViewBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, LinearLayout linearLayout3, TextView textView3, TextView textView4) {
        this.rootView = linearLayout;
        this.parkReservationContainer = linearLayout2;
        this.parkReservationCtaDescription = textView;
        this.parkReservationCtaIcon = textView2;
        this.parkReservationCtaLayout = linearLayout3;
        this.parkReservationHeader = textView3;
        this.parkReservationNoReservationsMessage = textView4;
    }

    public static IncludeParkReservationViewBinding bind(View view) {
        int i = R.id.park_reservation_container;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.park_reservation_cta_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.park_reservation_cta_icon;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.park_reservation_cta_layout;
                    LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.park_reservation_header;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.park_reservation_no_reservations_message;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                return new IncludeParkReservationViewBinding((LinearLayout) view, linearLayout, textView, textView2, linearLayout2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeParkReservationViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeParkReservationViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_park_reservation_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
