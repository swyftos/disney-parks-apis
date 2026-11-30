package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.select_time.views.OrionTimeSelectorView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectTimeHourFilterViewBinding implements a {
    private final OrionTimeSelectorView rootView;
    public final OrionTimeSelectorView selectHourFilterView;

    private OrionSelectTimeHourFilterViewBinding(OrionTimeSelectorView orionTimeSelectorView, OrionTimeSelectorView orionTimeSelectorView2) {
        this.rootView = orionTimeSelectorView;
        this.selectHourFilterView = orionTimeSelectorView2;
    }

    public static OrionSelectTimeHourFilterViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        OrionTimeSelectorView orionTimeSelectorView = (OrionTimeSelectorView) view;
        return new OrionSelectTimeHourFilterViewBinding(orionTimeSelectorView, orionTimeSelectorView);
    }

    public static OrionSelectTimeHourFilterViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionSelectTimeHourFilterViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_select_time_hour_filter_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public OrionTimeSelectorView getRoot() {
        return this.rootView;
    }
}
