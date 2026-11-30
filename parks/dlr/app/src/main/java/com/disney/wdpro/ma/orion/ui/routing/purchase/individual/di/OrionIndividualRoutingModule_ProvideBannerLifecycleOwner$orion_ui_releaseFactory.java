package com.disney.wdpro.ma.orion.ui.routing.purchase.individual.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionIndividualRoutingModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final OrionIndividualRoutingModule module;

    private OrionIndividualRoutingModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(OrionIndividualRoutingModule orionIndividualRoutingModule) {
        this.module = orionIndividualRoutingModule;
    }

    public static OrionIndividualRoutingModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(OrionIndividualRoutingModule orionIndividualRoutingModule) {
        return new OrionIndividualRoutingModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(orionIndividualRoutingModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(OrionIndividualRoutingModule orionIndividualRoutingModule) {
        return (u) i.e(orionIndividualRoutingModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m925get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
