package com.disney.wdpro.ma.orion.ui.legal.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLegalDetailsModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final OrionLegalDetailsModule module;

    private OrionLegalDetailsModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(OrionLegalDetailsModule orionLegalDetailsModule) {
        this.module = orionLegalDetailsModule;
    }

    public static OrionLegalDetailsModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(OrionLegalDetailsModule orionLegalDetailsModule) {
        return new OrionLegalDetailsModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(orionLegalDetailsModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(OrionLegalDetailsModule orionLegalDetailsModule) {
        return (u) i.e(orionLegalDetailsModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m461get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
