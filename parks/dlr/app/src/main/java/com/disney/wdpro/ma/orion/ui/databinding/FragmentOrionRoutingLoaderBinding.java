package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class FragmentOrionRoutingLoaderBinding implements a {
    public final OrionVistaLoaderOverlay loaderOverlay;
    private final OrionVistaLoaderOverlay rootView;

    private FragmentOrionRoutingLoaderBinding(OrionVistaLoaderOverlay orionVistaLoaderOverlay, OrionVistaLoaderOverlay orionVistaLoaderOverlay2) {
        this.rootView = orionVistaLoaderOverlay;
        this.loaderOverlay = orionVistaLoaderOverlay2;
    }

    public static FragmentOrionRoutingLoaderBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = (OrionVistaLoaderOverlay) view;
        return new FragmentOrionRoutingLoaderBinding(orionVistaLoaderOverlay, orionVistaLoaderOverlay);
    }

    public static FragmentOrionRoutingLoaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOrionRoutingLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_orion_routing_loader, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public OrionVistaLoaderOverlay getRoot() {
        return this.rootView;
    }
}
