package com.disney.wdpro.ma.orion.ui.booked_experiences.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionBookedExperienceModalFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final OrionBookedExperienceModalFragmentModule module;

    private OrionBookedExperienceModalFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule) {
        this.module = orionBookedExperienceModalFragmentModule;
    }

    public static OrionBookedExperienceModalFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule) {
        return new OrionBookedExperienceModalFragmentModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(orionBookedExperienceModalFragmentModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule) {
        return (u) i.e(orionBookedExperienceModalFragmentModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m20get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
