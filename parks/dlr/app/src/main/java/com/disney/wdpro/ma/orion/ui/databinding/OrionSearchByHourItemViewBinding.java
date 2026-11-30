package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.select_time.views.hour.OrionSearchByHourView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSearchByHourItemViewBinding implements a {
    private final OrionSearchByHourView rootView;
    public final OrionSearchByHourView searchByHourView;

    private OrionSearchByHourItemViewBinding(OrionSearchByHourView orionSearchByHourView, OrionSearchByHourView orionSearchByHourView2) {
        this.rootView = orionSearchByHourView;
        this.searchByHourView = orionSearchByHourView2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OrionSearchByHourItemViewBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        OrionSearchByHourView orionSearchByHourView = (OrionSearchByHourView) view;
        return new OrionSearchByHourItemViewBinding(orionSearchByHourView, orionSearchByHourView);
    }

    public static OrionSearchByHourItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionSearchByHourItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_search_by_hour_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public OrionSearchByHourView getRoot() {
        return this.rootView;
    }
}
