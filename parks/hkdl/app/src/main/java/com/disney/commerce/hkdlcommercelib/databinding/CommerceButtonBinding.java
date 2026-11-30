package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceButtonBinding implements a {
    public final HyperionButton button;
    private final HyperionButton rootView;

    private CommerceButtonBinding(HyperionButton hyperionButton, HyperionButton hyperionButton2) {
        this.rootView = hyperionButton;
        this.button = hyperionButton2;
    }

    public static CommerceButtonBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        HyperionButton hyperionButton = (HyperionButton) view;
        return new CommerceButtonBinding(hyperionButton, hyperionButton);
    }

    public static CommerceButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public HyperionButton getRoot() {
        return this.rootView;
    }
}
