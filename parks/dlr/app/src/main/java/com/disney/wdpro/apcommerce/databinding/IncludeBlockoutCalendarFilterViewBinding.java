package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class IncludeBlockoutCalendarFilterViewBinding implements a {
    public final TextView blockoutCalendarSelectedAnnualPassAdmissionDays;
    public final LinearLayout blockoutCalendarSelectedAnnualPassContainer;
    public final TextView blockoutCalendarSelectedAnnualPassType;
    public final LinearLayout calendarContainer;
    public final ExpandableFlowLayout filterContainer;
    private final LinearLayout rootView;

    private IncludeBlockoutCalendarFilterViewBinding(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, TextView textView2, LinearLayout linearLayout3, ExpandableFlowLayout expandableFlowLayout) {
        this.rootView = linearLayout;
        this.blockoutCalendarSelectedAnnualPassAdmissionDays = textView;
        this.blockoutCalendarSelectedAnnualPassContainer = linearLayout2;
        this.blockoutCalendarSelectedAnnualPassType = textView2;
        this.calendarContainer = linearLayout3;
        this.filterContainer = expandableFlowLayout;
    }

    public static IncludeBlockoutCalendarFilterViewBinding bind(View view) {
        ExpandableFlowLayout expandableFlowLayoutA;
        int i = R.id.blockout_calendar_selected_annual_pass_admission_days;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.blockout_calendar_selected_annual_pass_container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.blockout_calendar_selected_annual_pass_type;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.calendar_container;
                    LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                    if (linearLayout2 != null && (expandableFlowLayoutA = b.a(view, (i = R.id.filter_container))) != null) {
                        return new IncludeBlockoutCalendarFilterViewBinding((LinearLayout) view, textView, linearLayout, textView2, linearLayout2, expandableFlowLayoutA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeBlockoutCalendarFilterViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeBlockoutCalendarFilterViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_blockout_calendar_filter_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
