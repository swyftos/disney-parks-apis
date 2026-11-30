package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.select_time.views.OrionReserveTimeView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReserveTimeItemViewBinding implements a {
    public final OrionReserveTimeView reserveTimeView;
    private final OrionReserveTimeView rootView;

    private OrionReserveTimeItemViewBinding(OrionReserveTimeView orionReserveTimeView, OrionReserveTimeView orionReserveTimeView2) {
        this.rootView = orionReserveTimeView;
        this.reserveTimeView = orionReserveTimeView2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OrionReserveTimeItemViewBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        OrionReserveTimeView orionReserveTimeView = (OrionReserveTimeView) view;
        return new OrionReserveTimeItemViewBinding(orionReserveTimeView, orionReserveTimeView);
    }

    public static OrionReserveTimeItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionReserveTimeItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_reserve_time_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public OrionReserveTimeView getRoot() {
        return this.rootView;
    }
}
