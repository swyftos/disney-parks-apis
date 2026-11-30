package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.internal.DayModeRecyclerView;
import com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class CalendarViewBinding implements ViewBinding {
    public final LinearLayout calendarContainer;
    public final TextView calendarDayModeMainHeader;
    public final DayModeRecyclerView calendarDayModeRecycler;
    public final LinearLayout calendarHeader;
    public final FrameLayout calendarLegendsContainer;
    public final TextView calendarModeToggle;
    public final MonthModeRecyclerView calendarMonthModeRecycler;
    public final TextView calendarSecondaryHeader;
    private final LinearLayout rootView;

    private CalendarViewBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, DayModeRecyclerView dayModeRecyclerView, LinearLayout linearLayout3, FrameLayout frameLayout, TextView textView2, MonthModeRecyclerView monthModeRecyclerView, TextView textView3) {
        this.rootView = linearLayout;
        this.calendarContainer = linearLayout2;
        this.calendarDayModeMainHeader = textView;
        this.calendarDayModeRecycler = dayModeRecyclerView;
        this.calendarHeader = linearLayout3;
        this.calendarLegendsContainer = frameLayout;
        this.calendarModeToggle = textView2;
        this.calendarMonthModeRecycler = monthModeRecyclerView;
        this.calendarSecondaryHeader = textView3;
    }

    public static CalendarViewBinding bind(View view) {
        int i = R.id.calendar_container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.calendar_day_mode_main_header;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.calendar_day_mode_recycler;
                DayModeRecyclerView dayModeRecyclerView = (DayModeRecyclerView) ViewBindings.findChildViewById(view, i);
                if (dayModeRecyclerView != null) {
                    i = R.id.calendar_header;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.calendar_legends_container;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout != null) {
                            i = R.id.calendar_mode_toggle;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.calendar_month_mode_recycler;
                                MonthModeRecyclerView monthModeRecyclerView = (MonthModeRecyclerView) ViewBindings.findChildViewById(view, i);
                                if (monthModeRecyclerView != null) {
                                    i = R.id.calendar_secondary_header;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        return new CalendarViewBinding((LinearLayout) view, linearLayout, textView, dayModeRecyclerView, linearLayout2, frameLayout, textView2, monthModeRecyclerView, textView3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CalendarViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CalendarViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.calendar_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
