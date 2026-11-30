package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.widget.MonthViewCalendar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class CustomCalendarBinding implements ViewBinding {
    public final RecyclerView calendarDates;
    public final MonthViewCalendar calendarPicker;
    public final View divider;
    public final ImageView imgToggleCalendar;
    public final FrameLayout lytContainer;
    private final View rootView;
    public final TextView selectedDateMonth;
    public final TextView txtSelectADate;

    private CustomCalendarBinding(View view, RecyclerView recyclerView, MonthViewCalendar monthViewCalendar, View view2, ImageView imageView, FrameLayout frameLayout, TextView textView, TextView textView2) {
        this.rootView = view;
        this.calendarDates = recyclerView;
        this.calendarPicker = monthViewCalendar;
        this.divider = view2;
        this.imgToggleCalendar = imageView;
        this.lytContainer = frameLayout;
        this.selectedDateMonth = textView;
        this.txtSelectADate = textView2;
    }

    public static CustomCalendarBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.calendar_dates;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R.id.calendar_picker;
            MonthViewCalendar monthViewCalendar = (MonthViewCalendar) ViewBindings.findChildViewById(view, i);
            if (monthViewCalendar != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.divider))) != null) {
                i = R.id.img_toggle_calendar;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.lyt_container;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null) {
                        i = R.id.selected_date_month;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.txt_select_a_date;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                return new CustomCalendarBinding(view, recyclerView, monthViewCalendar, viewFindChildViewById, imageView, frameLayout, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CustomCalendarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.custom_calendar, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }
}
