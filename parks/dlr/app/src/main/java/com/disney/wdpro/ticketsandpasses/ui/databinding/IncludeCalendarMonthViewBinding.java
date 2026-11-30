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
public final class IncludeCalendarMonthViewBinding implements a {
    public final LinearLayout calendarContainer;
    public final LinearLayout rootContainer;
    private final LinearLayout rootView;
    public final TextView txtTicketsValidDates;

    private IncludeCalendarMonthViewBinding(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView) {
        this.rootView = linearLayout;
        this.calendarContainer = linearLayout2;
        this.rootContainer = linearLayout3;
        this.txtTicketsValidDates = textView;
    }

    public static IncludeCalendarMonthViewBinding bind(View view) {
        int i = R.id.calendar_container;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            LinearLayout linearLayout2 = (LinearLayout) view;
            int i2 = R.id.txt_tickets_valid_dates;
            TextView textView = (TextView) b.a(view, i2);
            if (textView != null) {
                return new IncludeCalendarMonthViewBinding(linearLayout2, linearLayout, linearLayout2, textView);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeCalendarMonthViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeCalendarMonthViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_calendar_month_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
