package com.disney.wdpro.ma.orion.ui.booked_experiences.di;

import com.disney.wdpro.ma.support.banner.MABannerFactory;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionBookedExperienceModalFragmentModule_ProvideBannerImplementationFactory implements e<MABannerFactory> {
    private final OrionBookedExperienceModalFragmentModule module;

    private OrionBookedExperienceModalFragmentModule_ProvideBannerImplementationFactory(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule) {
        this.module = orionBookedExperienceModalFragmentModule;
    }

    public static OrionBookedExperienceModalFragmentModule_ProvideBannerImplementationFactory create(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule) {
        return new OrionBookedExperienceModalFragmentModule_ProvideBannerImplementationFactory(orionBookedExperienceModalFragmentModule);
    }

    public static MABannerFactory provideBannerImplementation(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule) {
        return (MABannerFactory) i.e(orionBookedExperienceModalFragmentModule.provideBannerImplementation());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MABannerFactory m19get() {
        return provideBannerImplementation(this.module);
    }
}
