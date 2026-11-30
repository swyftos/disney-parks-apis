package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.dinecheckin.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineLocationServicesItemBinding implements a {
    public final DineCheckInLocationServicesViewBinding locationServicesViewGroup;
    private final FrameLayout rootView;

    private DineLocationServicesItemBinding(FrameLayout frameLayout, DineCheckInLocationServicesViewBinding dineCheckInLocationServicesViewBinding) {
        this.rootView = frameLayout;
        this.locationServicesViewGroup = dineCheckInLocationServicesViewBinding;
    }

    public static DineLocationServicesItemBinding bind(View view) {
        int i = R.id.locationServicesViewGroup;
        View viewA = b.a(view, i);
        if (viewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new DineLocationServicesItemBinding((FrameLayout) view, DineCheckInLocationServicesViewBinding.bind(viewA));
    }

    public static DineLocationServicesItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineLocationServicesItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_location_services_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
