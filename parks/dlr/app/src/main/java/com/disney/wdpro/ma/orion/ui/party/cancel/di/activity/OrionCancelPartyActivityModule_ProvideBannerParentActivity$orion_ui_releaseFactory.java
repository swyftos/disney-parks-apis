package com.disney.wdpro.ma.orion.ui.party.cancel.di.activity;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionCancelPartyActivityModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionCancelPartyActivityModule module;

    private OrionCancelPartyActivityModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionCancelPartyActivityModule orionCancelPartyActivityModule) {
        this.module = orionCancelPartyActivityModule;
    }

    public static OrionCancelPartyActivityModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionCancelPartyActivityModule orionCancelPartyActivityModule) {
        return new OrionCancelPartyActivityModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionCancelPartyActivityModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionCancelPartyActivityModule orionCancelPartyActivityModule) {
        return (r) i.e(orionCancelPartyActivityModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m602get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
