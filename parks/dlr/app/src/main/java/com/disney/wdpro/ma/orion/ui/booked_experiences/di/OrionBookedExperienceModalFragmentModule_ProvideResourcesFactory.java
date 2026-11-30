package com.disney.wdpro.ma.orion.ui.booked_experiences.di;

import android.content.res.Resources;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionBookedExperienceModalFragmentModule_ProvideResourcesFactory implements e<Resources> {
    private final OrionBookedExperienceModalFragmentModule module;

    private OrionBookedExperienceModalFragmentModule_ProvideResourcesFactory(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule) {
        this.module = orionBookedExperienceModalFragmentModule;
    }

    public static OrionBookedExperienceModalFragmentModule_ProvideResourcesFactory create(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule) {
        return new OrionBookedExperienceModalFragmentModule_ProvideResourcesFactory(orionBookedExperienceModalFragmentModule);
    }

    public static Resources provideResources(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule) {
        return (Resources) i.e(orionBookedExperienceModalFragmentModule.provideResources());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Resources m26get() {
        return provideResources(this.module);
    }
}
