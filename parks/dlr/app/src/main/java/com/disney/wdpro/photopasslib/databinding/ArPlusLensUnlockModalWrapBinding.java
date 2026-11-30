package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ar_plus.unlock.presentation.ui.ARPlusUnlockView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ArPlusLensUnlockModalWrapBinding implements a {
    private final ARPlusUnlockView rootView;

    private ArPlusLensUnlockModalWrapBinding(ARPlusUnlockView aRPlusUnlockView) {
        this.rootView = aRPlusUnlockView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArPlusLensUnlockModalWrapBinding bind(View view) {
        if (view != 0) {
            return new ArPlusLensUnlockModalWrapBinding((ARPlusUnlockView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ArPlusLensUnlockModalWrapBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ArPlusLensUnlockModalWrapBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ar_plus_lens_unlock_modal_wrap, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ARPlusUnlockView getRoot() {
        return this.rootView;
    }
}
