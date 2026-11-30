package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ar_plus.gate.presentation.ui.ARPlusGateModalView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ArPlusGateModalWrapBinding implements a {
    private final ARPlusGateModalView rootView;

    private ArPlusGateModalWrapBinding(ARPlusGateModalView aRPlusGateModalView) {
        this.rootView = aRPlusGateModalView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArPlusGateModalWrapBinding bind(View view) {
        if (view != 0) {
            return new ArPlusGateModalWrapBinding((ARPlusGateModalView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ArPlusGateModalWrapBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ArPlusGateModalWrapBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ar_plus_gate_modal_wrap, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ARPlusGateModalView getRoot() {
        return this.rootView;
    }
}
