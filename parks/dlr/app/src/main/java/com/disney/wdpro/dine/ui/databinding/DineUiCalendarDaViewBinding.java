package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dine.mvvm.common.view.DineDisneyCalendarView;
import com.disney.wdpro.dine.ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiCalendarDaViewBinding implements a {
    private final DineDisneyCalendarView rootView;

    private DineUiCalendarDaViewBinding(DineDisneyCalendarView dineDisneyCalendarView) {
        this.rootView = dineDisneyCalendarView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static DineUiCalendarDaViewBinding bind(View view) {
        if (view != 0) {
            return new DineUiCalendarDaViewBinding((DineDisneyCalendarView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static DineUiCalendarDaViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiCalendarDaViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_calendar_da_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public DineDisneyCalendarView getRoot() {
        return this.rootView;
    }
}
