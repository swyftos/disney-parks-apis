package com.disney.wdpro.ma.orion.ui.intro.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLandingModule_ProvideCallingClassFactory implements e<String> {
    private final OrionLandingModule module;

    private OrionLandingModule_ProvideCallingClassFactory(OrionLandingModule orionLandingModule) {
        this.module = orionLandingModule;
    }

    public static OrionLandingModule_ProvideCallingClassFactory create(OrionLandingModule orionLandingModule) {
        return new OrionLandingModule_ProvideCallingClassFactory(orionLandingModule);
    }

    public static String provideCallingClass(OrionLandingModule orionLandingModule) {
        return (String) i.e(orionLandingModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
