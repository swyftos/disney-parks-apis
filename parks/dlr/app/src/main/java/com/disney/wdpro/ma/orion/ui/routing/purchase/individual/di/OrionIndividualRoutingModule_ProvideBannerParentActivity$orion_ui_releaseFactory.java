package com.disney.wdpro.ma.orion.ui.routing.purchase.individual.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionIndividualRoutingModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionIndividualRoutingModule module;

    private OrionIndividualRoutingModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionIndividualRoutingModule orionIndividualRoutingModule) {
        this.module = orionIndividualRoutingModule;
    }

    public static OrionIndividualRoutingModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionIndividualRoutingModule orionIndividualRoutingModule) {
        return new OrionIndividualRoutingModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionIndividualRoutingModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionIndividualRoutingModule orionIndividualRoutingModule) {
        return (r) i.e(orionIndividualRoutingModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m926get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
