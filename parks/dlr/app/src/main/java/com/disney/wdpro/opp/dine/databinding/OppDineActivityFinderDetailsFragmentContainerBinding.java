package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineActivityFinderDetailsFragmentContainerBinding implements a {
    public final FrameLayout fragmentContainer;
    public final OppDineArrivalWindowsLoaderViewBinding oppDineArrivalWindow;
    private final FrameLayout rootView;

    private OppDineActivityFinderDetailsFragmentContainerBinding(FrameLayout frameLayout, FrameLayout frameLayout2, OppDineArrivalWindowsLoaderViewBinding oppDineArrivalWindowsLoaderViewBinding) {
        this.rootView = frameLayout;
        this.fragmentContainer = frameLayout2;
        this.oppDineArrivalWindow = oppDineArrivalWindowsLoaderViewBinding;
    }

    public static OppDineActivityFinderDetailsFragmentContainerBinding bind(View view) {
        View viewA;
        int i = R.id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout == null || (viewA = b.a(view, (i = R.id.opp_dine_arrival_window))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new OppDineActivityFinderDetailsFragmentContainerBinding((FrameLayout) view, frameLayout, OppDineArrivalWindowsLoaderViewBinding.bind(viewA));
    }

    public static OppDineActivityFinderDetailsFragmentContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineActivityFinderDetailsFragmentContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_activity_finder_details_fragment_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
