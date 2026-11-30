package com.disney.wdpro.ma.orion.ui.intro.di;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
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
