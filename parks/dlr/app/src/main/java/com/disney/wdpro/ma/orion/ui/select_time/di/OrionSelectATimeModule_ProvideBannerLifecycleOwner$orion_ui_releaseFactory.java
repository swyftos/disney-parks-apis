package com.disney.wdpro.ma.orion.ui.select_time.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectATimeModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final OrionSelectATimeModule module;

    private OrionSelectATimeModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(OrionSelectATimeModule orionSelectATimeModule) {
        this.module = orionSelectATimeModule;
    }

    public static OrionSelectATimeModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(OrionSelectATimeModule orionSelectATimeModule) {
        return new OrionSelectATimeModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(orionSelectATimeModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(OrionSelectATimeModule orionSelectATimeModule) {
        return (u) i.e(orionSelectATimeModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m943get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
