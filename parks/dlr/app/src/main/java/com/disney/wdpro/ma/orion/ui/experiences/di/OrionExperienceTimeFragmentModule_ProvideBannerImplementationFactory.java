package com.disney.wdpro.ma.orion.ui.experiences.di;

import com.disney.wdpro.ma.support.banner.MABannerFactory;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceTimeFragmentModule_ProvideBannerImplementationFactory implements e<MABannerFactory> {
    private final OrionExperienceTimeFragmentModule module;

    private OrionExperienceTimeFragmentModule_ProvideBannerImplementationFactory(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule) {
        this.module = orionExperienceTimeFragmentModule;
    }

    public static OrionExperienceTimeFragmentModule_ProvideBannerImplementationFactory create(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule) {
        return new OrionExperienceTimeFragmentModule_ProvideBannerImplementationFactory(orionExperienceTimeFragmentModule);
    }

    public static MABannerFactory provideBannerImplementation(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule) {
        return (MABannerFactory) i.e(orionExperienceTimeFragmentModule.provideBannerImplementation());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MABannerFactory m275get() {
        return provideBannerImplementation(this.module);
    }
}
