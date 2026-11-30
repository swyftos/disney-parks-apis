package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.base_sales_ui_lib.views.ProgressLoaderBlocking;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes33.dex */
public final class FragmentApDemographicInfoFragmentExtBinding implements a {
    public final FrameLayout baseViewContainer;
    public final ProgressLoaderBlocking progressLoaderBlocking;
    private final FrameLayout rootView;

    private FragmentApDemographicInfoFragmentExtBinding(FrameLayout frameLayout, FrameLayout frameLayout2, ProgressLoaderBlocking progressLoaderBlocking) {
        this.rootView = frameLayout;
        this.baseViewContainer = frameLayout2;
        this.progressLoaderBlocking = progressLoaderBlocking;
    }

    public static FragmentApDemographicInfoFragmentExtBinding bind(View view) {
        ProgressLoaderBlocking progressLoaderBlockingA;
        int i = R.id.base_view_container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout == null || (progressLoaderBlockingA = b.a(view, (i = R.id.progress_loader_blocking))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FragmentApDemographicInfoFragmentExtBinding((FrameLayout) view, frameLayout, progressLoaderBlockingA);
    }

    public static FragmentApDemographicInfoFragmentExtBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentApDemographicInfoFragmentExtBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ap_demographic_info_fragment_ext, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
