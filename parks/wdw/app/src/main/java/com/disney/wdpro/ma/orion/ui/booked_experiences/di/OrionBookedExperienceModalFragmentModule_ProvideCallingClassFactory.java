package com.disney.wdpro.ma.orion.ui.booked_experiences.di;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionBookedExperienceModalFragmentModule_ProvideCallingClassFactory implements e<String> {
    private final OrionBookedExperienceModalFragmentModule module;

    private OrionBookedExperienceModalFragmentModule_ProvideCallingClassFactory(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule) {
        this.module = orionBookedExperienceModalFragmentModule;
    }

    public static OrionBookedExperienceModalFragmentModule_ProvideCallingClassFactory create(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule) {
        return new OrionBookedExperienceModalFragmentModule_ProvideCallingClassFactory(orionBookedExperienceModalFragmentModule);
    }

    public static String provideCallingClass(OrionBookedExperienceModalFragmentModule orionBookedExperienceModalFragmentModule) {
        return (String) i.e(orionBookedExperienceModalFragmentModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
