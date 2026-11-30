package com.disney.wdpro.ma.orion.ui.jam.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionJamUIModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final OrionJamUIModule module;

    private OrionJamUIModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(OrionJamUIModule orionJamUIModule) {
        this.module = orionJamUIModule;
    }

    public static OrionJamUIModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(OrionJamUIModule orionJamUIModule) {
        return new OrionJamUIModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(orionJamUIModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(OrionJamUIModule orionJamUIModule) {
        return (u) i.e(orionJamUIModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m454get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
