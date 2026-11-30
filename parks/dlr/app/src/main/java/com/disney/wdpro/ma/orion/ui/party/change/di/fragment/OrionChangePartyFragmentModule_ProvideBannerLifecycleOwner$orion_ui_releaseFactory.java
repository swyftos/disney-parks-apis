package com.disney.wdpro.ma.orion.ui.party.change.di.fragment;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final OrionChangePartyFragmentModule module;

    private OrionChangePartyFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(OrionChangePartyFragmentModule orionChangePartyFragmentModule) {
        this.module = orionChangePartyFragmentModule;
    }

    public static OrionChangePartyFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(OrionChangePartyFragmentModule orionChangePartyFragmentModule) {
        return new OrionChangePartyFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(orionChangePartyFragmentModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(OrionChangePartyFragmentModule orionChangePartyFragmentModule) {
        return (u) i.e(orionChangePartyFragmentModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m627get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
