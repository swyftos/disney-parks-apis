package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.dinecheckin.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class PreCheckInLocationServicesFragmentBinding implements a {
    public final FrameLayout containerLocationServicesDisabled;
    public final DineCheckInLocationServicesViewBinding containerView;
    private final FrameLayout rootView;

    private PreCheckInLocationServicesFragmentBinding(FrameLayout frameLayout, FrameLayout frameLayout2, DineCheckInLocationServicesViewBinding dineCheckInLocationServicesViewBinding) {
        this.rootView = frameLayout;
        this.containerLocationServicesDisabled = frameLayout2;
        this.containerView = dineCheckInLocationServicesViewBinding;
    }

    public static PreCheckInLocationServicesFragmentBinding bind(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.containerView;
        View viewA = b.a(view, i);
        if (viewA != null) {
            return new PreCheckInLocationServicesFragmentBinding(frameLayout, frameLayout, DineCheckInLocationServicesViewBinding.bind(viewA));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PreCheckInLocationServicesFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PreCheckInLocationServicesFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pre_check_in_location_services_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
