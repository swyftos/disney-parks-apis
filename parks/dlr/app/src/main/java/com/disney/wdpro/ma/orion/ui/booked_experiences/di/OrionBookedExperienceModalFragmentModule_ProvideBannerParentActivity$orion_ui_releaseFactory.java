package com.disney.wdpro.ma.orion.ui.booked_experiences.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionBookedExperienceModalFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionBookedExperienceModalFragmentModule module;

    private OrionBookedExperienceModalFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule) {
        this.module = orionBookedExperienceModalFragmentModule;
    }

    public static OrionBookedExperienceModalFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule) {
        return new OrionBookedExperienceModalFragmentModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionBookedExperienceModalFragmentModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule) {
        return (r) i.e(orionBookedExperienceModalFragmentModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m21get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
