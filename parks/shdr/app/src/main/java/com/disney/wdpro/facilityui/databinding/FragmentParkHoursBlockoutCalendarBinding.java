package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentParkHoursBlockoutCalendarBinding implements ViewBinding {
    public final ScrollView blockOutScrollContainer;
    public final TextView blockedOutCalendarDisclaimer;
    public final HeaderBlockoutCalendarBinding parkHourHeader;
    private final ScrollView rootView;

    private FragmentParkHoursBlockoutCalendarBinding(ScrollView scrollView, ScrollView scrollView2, TextView textView, HeaderBlockoutCalendarBinding headerBlockoutCalendarBinding) {
        this.rootView = scrollView;
        this.blockOutScrollContainer = scrollView2;
        this.blockedOutCalendarDisclaimer = textView;
        this.parkHourHeader = headerBlockoutCalendarBinding;
    }

    public static FragmentParkHoursBlockoutCalendarBinding bind(View view) {
        View viewFindChildViewById;
        ScrollView scrollView = (ScrollView) view;
        int i = R.id.blocked_out_calendar_disclaimer;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView == null || (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.park_hour_header))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FragmentParkHoursBlockoutCalendarBinding(scrollView, scrollView, textView, HeaderBlockoutCalendarBinding.bind(viewFindChildViewById));
    }

    public static FragmentParkHoursBlockoutCalendarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentParkHoursBlockoutCalendarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_park_hours_blockout_calendar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }
}
