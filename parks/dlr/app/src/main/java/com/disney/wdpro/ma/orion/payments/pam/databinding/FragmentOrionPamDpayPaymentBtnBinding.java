package com.disney.wdpro.ma.orion.payments.pam.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.ma.orion.payments.pam.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class FragmentOrionPamDpayPaymentBtnBinding implements a {
    public final FrameLayout pamDpayFragmentContainer;
    private final FrameLayout rootView;

    private FragmentOrionPamDpayPaymentBtnBinding(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.pamDpayFragmentContainer = frameLayout2;
    }

    public static FragmentOrionPamDpayPaymentBtnBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new FragmentOrionPamDpayPaymentBtnBinding(frameLayout, frameLayout);
    }

    public static FragmentOrionPamDpayPaymentBtnBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOrionPamDpayPaymentBtnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_orion_pam_dpay_payment_btn, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
