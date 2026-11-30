package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class FragmentCreditCardBinding implements a {
    public final FragmentContainerView dpayContainer;
    private final FragmentContainerView rootView;

    private FragmentCreditCardBinding(FragmentContainerView fragmentContainerView, FragmentContainerView fragmentContainerView2) {
        this.rootView = fragmentContainerView;
        this.dpayContainer = fragmentContainerView2;
    }

    public static FragmentCreditCardBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FragmentContainerView fragmentContainerView = (FragmentContainerView) view;
        return new FragmentCreditCardBinding(fragmentContainerView, fragmentContainerView);
    }

    public static FragmentCreditCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentCreditCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_credit_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FragmentContainerView getRoot() {
        return this.rootView;
    }
}
