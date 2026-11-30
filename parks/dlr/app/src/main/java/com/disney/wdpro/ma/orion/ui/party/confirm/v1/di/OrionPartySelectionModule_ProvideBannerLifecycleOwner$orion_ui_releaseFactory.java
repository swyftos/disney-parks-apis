package com.disney.wdpro.ma.orion.ui.party.confirm.v1.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartySelectionModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final OrionPartySelectionModule module;

    private OrionPartySelectionModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(OrionPartySelectionModule orionPartySelectionModule) {
        this.module = orionPartySelectionModule;
    }

    public static OrionPartySelectionModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(OrionPartySelectionModule orionPartySelectionModule) {
        return new OrionPartySelectionModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(orionPartySelectionModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(OrionPartySelectionModule orionPartySelectionModule) {
        return (u) i.e(orionPartySelectionModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m679get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
