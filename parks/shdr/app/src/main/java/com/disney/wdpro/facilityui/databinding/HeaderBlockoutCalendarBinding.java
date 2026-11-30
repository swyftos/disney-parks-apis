package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.ExpandableFlowLayout;
import com.disney.wdpro.support.calendar.DisneyCalendarView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HeaderBlockoutCalendarBinding implements ViewBinding {
    public final DisneyCalendarView apBlockOutCalendar;
    public final FrameLayout calendarContainer;
    public final ExpandableFlowLayout filterContainer;
    private final LinearLayout rootView;

    private HeaderBlockoutCalendarBinding(LinearLayout linearLayout, DisneyCalendarView disneyCalendarView, FrameLayout frameLayout, ExpandableFlowLayout expandableFlowLayout) {
        this.rootView = linearLayout;
        this.apBlockOutCalendar = disneyCalendarView;
        this.calendarContainer = frameLayout;
        this.filterContainer = expandableFlowLayout;
    }

    public static HeaderBlockoutCalendarBinding bind(View view) {
        int i = R.id.ap_block_out_calendar;
        DisneyCalendarView disneyCalendarView = (DisneyCalendarView) ViewBindings.findChildViewById(view, i);
        if (disneyCalendarView != null) {
            i = R.id.calendar_container;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.filter_container;
                ExpandableFlowLayout expandableFlowLayout = (ExpandableFlowLayout) ViewBindings.findChildViewById(view, i);
                if (expandableFlowLayout != null) {
                    return new HeaderBlockoutCalendarBinding((LinearLayout) view, disneyCalendarView, frameLayout, expandableFlowLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static HeaderBlockoutCalendarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static HeaderBlockoutCalendarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.header_blockout_calendar, viewGroup, false);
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
