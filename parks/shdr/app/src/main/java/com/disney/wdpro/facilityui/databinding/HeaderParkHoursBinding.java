package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.calendar.DisneyCalendarView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HeaderParkHoursBinding implements ViewBinding {
    public final DisneyCalendarView magicCalendar;
    private final View rootView;
    public final TextView todayDate;

    private HeaderParkHoursBinding(View view, DisneyCalendarView disneyCalendarView, TextView textView) {
        this.rootView = view;
        this.magicCalendar = disneyCalendarView;
        this.todayDate = textView;
    }

    public static HeaderParkHoursBinding bind(View view) {
        int i = R.id.magic_calendar;
        DisneyCalendarView disneyCalendarView = (DisneyCalendarView) ViewBindings.findChildViewById(view, i);
        if (disneyCalendarView != null) {
            i = R.id.today_date;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new HeaderParkHoursBinding(view, disneyCalendarView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static HeaderParkHoursBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.header_park_hours, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }
}
