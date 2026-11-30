package com.disney.wdpro.ma.orion.ui.jam.di;

import androidx.fragment.app.r;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionJamUIModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionJamUIModule module;

    private OrionJamUIModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionJamUIModule orionJamUIModule) {
        this.module = orionJamUIModule;
    }

    public static OrionJamUIModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionJamUIModule orionJamUIModule) {
        return new OrionJamUIModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionJamUIModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionJamUIModule orionJamUIModule) {
        return (r) i.e(orionJamUIModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m455get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
