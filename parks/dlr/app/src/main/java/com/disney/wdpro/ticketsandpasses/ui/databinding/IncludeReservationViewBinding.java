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
public final class IncludeReservationViewBinding implements a {
    public final View horizontalLineHeader;
    public final LinearLayout layoutReservationSection;
    public final LinearLayout reservationContainer;
    private final LinearLayout rootView;
    public final LinearLayout ticketAndPassesReservationSubContainer;
    public final TextView txtReservationHeader;
    public final TextView txtReservationSubHeader;
    public final TextView txtReservationValidationMessage;

    private IncludeReservationViewBinding(LinearLayout linearLayout, View view, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.horizontalLineHeader = view;
        this.layoutReservationSection = linearLayout2;
        this.reservationContainer = linearLayout3;
        this.ticketAndPassesReservationSubContainer = linearLayout4;
        this.txtReservationHeader = textView;
        this.txtReservationSubHeader = textView2;
        this.txtReservationValidationMessage = textView3;
    }

    public static IncludeReservationViewBinding bind(View view) {
        int i = R.id.horizontal_line_header;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.layout_reservation_section;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.reservation_container;
                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                if (linearLayout2 != null) {
                    i = R.id.ticket_and_passes_reservation_sub_container;
                    LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                    if (linearLayout3 != null) {
                        i = R.id.txt_reservation_header;
                        TextView textView = (TextView) b.a(view, i);
                        if (textView != null) {
                            i = R.id.txt_reservation_sub_header;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                i = R.id.txt_reservation_validation_message;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null) {
                                    return new IncludeReservationViewBinding((LinearLayout) view, viewA, linearLayout, linearLayout2, linearLayout3, textView, textView2, textView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeReservationViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeReservationViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_reservation_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
