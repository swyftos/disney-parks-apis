package com.disney.wdpro.ma.orion.ui.experiences.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceTimeFragmentModule_ProvideCallingClassFactory implements e<String> {
    private final OrionExperienceTimeFragmentModule module;

    private OrionExperienceTimeFragmentModule_ProvideCallingClassFactory(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule) {
        this.module = orionExperienceTimeFragmentModule;
    }

    public static OrionExperienceTimeFragmentModule_ProvideCallingClassFactory create(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule) {
        return new OrionExperienceTimeFragmentModule_ProvideCallingClassFactory(orionExperienceTimeFragmentModule);
    }

    public static String provideCallingClass(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule) {
        return (String) i.e(orionExperienceTimeFragmentModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
