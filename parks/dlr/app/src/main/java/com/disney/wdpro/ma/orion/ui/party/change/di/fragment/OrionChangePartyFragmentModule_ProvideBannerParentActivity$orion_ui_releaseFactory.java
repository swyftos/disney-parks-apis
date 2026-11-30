package com.disney.wdpro.ma.orion.ui.party.change.di.fragment;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionChangePartyFragmentModule module;

    private OrionChangePartyFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionChangePartyFragmentModule orionChangePartyFragmentModule) {
        this.module = orionChangePartyFragmentModule;
    }

    public static OrionChangePartyFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionChangePartyFragmentModule orionChangePartyFragmentModule) {
        return new OrionChangePartyFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionChangePartyFragmentModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionChangePartyFragmentModule orionChangePartyFragmentModule) {
        return (r) i.e(orionChangePartyFragmentModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m628get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
