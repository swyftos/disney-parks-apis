package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiSaveSpecialRequestsRecyclerItemBinding implements a {
    public final HyperionButton btnSaveSpecialRequests;
    private final HyperionButton rootView;

    private DineUiSaveSpecialRequestsRecyclerItemBinding(HyperionButton hyperionButton, HyperionButton hyperionButton2) {
        this.rootView = hyperionButton;
        this.btnSaveSpecialRequests = hyperionButton2;
    }

    public static DineUiSaveSpecialRequestsRecyclerItemBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        HyperionButton hyperionButton = (HyperionButton) view;
        return new DineUiSaveSpecialRequestsRecyclerItemBinding(hyperionButton, hyperionButton);
    }

    public static DineUiSaveSpecialRequestsRecyclerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiSaveSpecialRequestsRecyclerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_save_special_requests_recycler_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public HyperionButton getRoot() {
        return this.rootView;
    }
}
