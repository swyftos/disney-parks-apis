package com.disney.wdpro.ma.orion.ui.experiences.di;

import androidx.fragment.app.r;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionExperienceTimeFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionExperienceTimeFragmentModule module;

    private OrionExperienceTimeFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule) {
        this.module = orionExperienceTimeFragmentModule;
    }

    public static OrionExperienceTimeFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule) {
        return new OrionExperienceTimeFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionExperienceTimeFragmentModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule) {
        return (r) i.e(orionExperienceTimeFragmentModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m277get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
