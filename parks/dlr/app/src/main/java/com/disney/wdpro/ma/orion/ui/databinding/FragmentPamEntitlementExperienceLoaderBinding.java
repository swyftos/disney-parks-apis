package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class FragmentPamEntitlementExperienceLoaderBinding implements a {
    public final OrionVistaLoaderOverlay pamEntitlementExperienceLoader;
    private final OrionVistaLoaderOverlay rootView;

    private FragmentPamEntitlementExperienceLoaderBinding(OrionVistaLoaderOverlay orionVistaLoaderOverlay, OrionVistaLoaderOverlay orionVistaLoaderOverlay2) {
        this.rootView = orionVistaLoaderOverlay;
        this.pamEntitlementExperienceLoader = orionVistaLoaderOverlay2;
    }

    public static FragmentPamEntitlementExperienceLoaderBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = (OrionVistaLoaderOverlay) view;
        return new FragmentPamEntitlementExperienceLoaderBinding(orionVistaLoaderOverlay, orionVistaLoaderOverlay);
    }

    public static FragmentPamEntitlementExperienceLoaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentPamEntitlementExperienceLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_pam_entitlement_experience_loader, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public OrionVistaLoaderOverlay getRoot() {
        return this.rootView;
    }
}
