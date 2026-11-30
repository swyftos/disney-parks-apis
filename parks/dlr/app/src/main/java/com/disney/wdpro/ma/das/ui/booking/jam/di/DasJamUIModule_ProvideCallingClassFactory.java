package com.disney.wdpro.ma.das.ui.booking.jam.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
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
