package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ViewDineRestaurantDetailViewAvailableOptionsItemBinding implements a {
    public final HyperionButton buttonAvailableTimes;
    private final HyperionButton rootView;

    private ViewDineRestaurantDetailViewAvailableOptionsItemBinding(HyperionButton hyperionButton, HyperionButton hyperionButton2) {
        this.rootView = hyperionButton;
        this.buttonAvailableTimes = hyperionButton2;
    }

    public static ViewDineRestaurantDetailViewAvailableOptionsItemBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        HyperionButton hyperionButton = (HyperionButton) view;
        return new ViewDineRestaurantDetailViewAvailableOptionsItemBinding(hyperionButton, hyperionButton);
    }

    public static ViewDineRestaurantDetailViewAvailableOptionsItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewDineRestaurantDetailViewAvailableOptionsItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_dine_restaurant_detail_view_available_options_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public HyperionButton getRoot() {
        return this.rootView;
    }
}
