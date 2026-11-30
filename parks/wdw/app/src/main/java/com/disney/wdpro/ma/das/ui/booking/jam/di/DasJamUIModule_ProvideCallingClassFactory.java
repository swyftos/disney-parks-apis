package com.disney.wdpro.ma.das.ui.booking.jam.di;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes7.dex */
public final class DasJamUIModule_ProvideCallingClassFactory implements e<String> {
    private final DasJamUIModule module;

    private DasJamUIModule_ProvideCallingClassFactory(DasJamUIModule dasJamUIModule) {
        this.module = dasJamUIModule;
    }

    public static DasJamUIModule_ProvideCallingClassFactory create(DasJamUIModule dasJamUIModule) {
        return new DasJamUIModule_ProvideCallingClassFactory(dasJamUIModule);
    }

    public static String provideCallingClass(DasJamUIModule dasJamUIModule) {
        return (String) i.e(dasJamUIModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
