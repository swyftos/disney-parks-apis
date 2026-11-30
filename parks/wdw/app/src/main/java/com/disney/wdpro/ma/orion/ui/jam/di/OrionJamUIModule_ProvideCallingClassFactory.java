package com.disney.wdpro.ma.orion.ui.jam.di;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionJamUIModule_ProvideCallingClassFactory implements e<String> {
    private final OrionJamUIModule module;

    private OrionJamUIModule_ProvideCallingClassFactory(OrionJamUIModule orionJamUIModule) {
        this.module = orionJamUIModule;
    }

    public static OrionJamUIModule_ProvideCallingClassFactory create(OrionJamUIModule orionJamUIModule) {
        return new OrionJamUIModule_ProvideCallingClassFactory(orionJamUIModule);
    }

    public static String provideCallingClass(OrionJamUIModule orionJamUIModule) {
        return (String) i.e(orionJamUIModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
