package com.disney.wdpro.ma.orion.ui.party.confirm.v1.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartySelectionModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionPartySelectionModule module;

    private OrionPartySelectionModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionPartySelectionModule orionPartySelectionModule) {
        this.module = orionPartySelectionModule;
    }

    public static OrionPartySelectionModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionPartySelectionModule orionPartySelectionModule) {
        return new OrionPartySelectionModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionPartySelectionModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionPartySelectionModule orionPartySelectionModule) {
        return (r) i.e(orionPartySelectionModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m680get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
