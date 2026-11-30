package com.disney.wdpro.ma.support.list_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.support.list_ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaItemHyperionButtonBinding implements a {
    public final HyperionButton maHyperionButton;
    private final HyperionButton rootView;

    private MaItemHyperionButtonBinding(HyperionButton hyperionButton, HyperionButton hyperionButton2) {
        this.rootView = hyperionButton;
        this.maHyperionButton = hyperionButton2;
    }

    public static MaItemHyperionButtonBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        HyperionButton hyperionButton = (HyperionButton) view;
        return new MaItemHyperionButtonBinding(hyperionButton, hyperionButton);
    }

    public static MaItemHyperionButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaItemHyperionButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_item_hyperion_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public HyperionButton getRoot() {
        return this.rootView;
    }
}
