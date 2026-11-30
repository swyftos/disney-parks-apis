package com.disney.wdpro.ma.orion.ui.dead_end.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDeadEndModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final OrionDeadEndModule module;

    private OrionDeadEndModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(OrionDeadEndModule orionDeadEndModule) {
        this.module = orionDeadEndModule;
    }

    public static OrionDeadEndModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(OrionDeadEndModule orionDeadEndModule) {
        return new OrionDeadEndModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(orionDeadEndModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(OrionDeadEndModule orionDeadEndModule) {
        return (u) i.e(orionDeadEndModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m183get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
