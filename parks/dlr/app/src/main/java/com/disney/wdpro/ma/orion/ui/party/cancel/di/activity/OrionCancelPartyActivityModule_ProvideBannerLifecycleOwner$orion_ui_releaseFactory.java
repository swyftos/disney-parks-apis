package com.disney.wdpro.ma.orion.ui.party.cancel.di.activity;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionCancelPartyActivityModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final OrionCancelPartyActivityModule module;

    private OrionCancelPartyActivityModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(OrionCancelPartyActivityModule orionCancelPartyActivityModule) {
        this.module = orionCancelPartyActivityModule;
    }

    public static OrionCancelPartyActivityModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(OrionCancelPartyActivityModule orionCancelPartyActivityModule) {
        return new OrionCancelPartyActivityModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(orionCancelPartyActivityModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(OrionCancelPartyActivityModule orionCancelPartyActivityModule) {
        return (u) i.e(orionCancelPartyActivityModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m601get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
