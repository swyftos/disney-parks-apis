package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class IncludeCalendarWeekViewBinding implements a {
    private final LinearLayout rootView;
    public final LinearLayout ticketsAndPassesCalendarContainer;
    public final LinearLayout ticketsAndPassesCalendarLayout;
    public final DisneyCalendarView ticketsAndPassesMagicCalendar;
    public final TextView txtBlockoutCalendar;

    private IncludeCalendarWeekViewBinding(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, DisneyCalendarView disneyCalendarView, TextView textView) {
        this.rootView = linearLayout;
        this.ticketsAndPassesCalendarContainer = linearLayout2;
        this.ticketsAndPassesCalendarLayout = linearLayout3;
        this.ticketsAndPassesMagicCalendar = disneyCalendarView;
        this.txtBlockoutCalendar = textView;
    }

    public static IncludeCalendarWeekViewBinding bind(View view) {
        DisneyCalendarView disneyCalendarViewA;
        int i = R.id.tickets_and_passes_calendar_container;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.tickets_and_passes_calendar_layout;
            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
            if (linearLayout2 != null && (disneyCalendarViewA = b.a(view, (i = R.id.tickets_and_passes_magic_calendar))) != null) {
                i = R.id.txt_blockout_calendar;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new IncludeCalendarWeekViewBinding((LinearLayout) view, linearLayout, linearLayout2, disneyCalendarViewA, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeCalendarWeekViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeCalendarWeekViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_calendar_week_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
