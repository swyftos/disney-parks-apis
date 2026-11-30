package com.disney.wdpro.ma.orion.ui.experiences.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceTimeFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final OrionExperienceTimeFragmentModule module;

    private OrionExperienceTimeFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule) {
        this.module = orionExperienceTimeFragmentModule;
    }

    public static OrionExperienceTimeFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule) {
        return new OrionExperienceTimeFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(orionExperienceTimeFragmentModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule) {
        return (u) i.e(orionExperienceTimeFragmentModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m276get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
