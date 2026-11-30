package com.disney.wdpro.tangram_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.tangram_ui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ViewCalendarWrapperBinding implements ViewBinding {
    public final DisneyCalendarView calendar;
    private final LinearLayoutCompat rootView;

    private ViewCalendarWrapperBinding(LinearLayoutCompat linearLayoutCompat, DisneyCalendarView disneyCalendarView) {
        this.rootView = linearLayoutCompat;
        this.calendar = disneyCalendarView;
    }

    public static ViewCalendarWrapperBinding bind(View view) {
        int i = R.id.calendar;
        DisneyCalendarView disneyCalendarView = (DisneyCalendarView) ViewBindings.findChildViewById(view, i);
        if (disneyCalendarView != null) {
            return new ViewCalendarWrapperBinding((LinearLayoutCompat) view, disneyCalendarView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewCalendarWrapperBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewCalendarWrapperBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_calendar_wrapper, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }
}
