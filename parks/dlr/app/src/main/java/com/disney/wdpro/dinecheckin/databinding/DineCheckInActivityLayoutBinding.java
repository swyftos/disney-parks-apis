package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.dinecheckin.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInActivityLayoutBinding implements a {
    public final DineCheckInLoadingViewBinding loadingView;
    private final FrameLayout rootView;

    private DineCheckInActivityLayoutBinding(FrameLayout frameLayout, DineCheckInLoadingViewBinding dineCheckInLoadingViewBinding) {
        this.rootView = frameLayout;
        this.loadingView = dineCheckInLoadingViewBinding;
    }

    public static DineCheckInActivityLayoutBinding bind(View view) {
        int i = R.id.loadingView;
        View viewA = b.a(view, i);
        if (viewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new DineCheckInActivityLayoutBinding((FrameLayout) view, DineCheckInLoadingViewBinding.bind(viewA));
    }

    public static DineCheckInActivityLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInActivityLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_activity_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
