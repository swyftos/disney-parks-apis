package com.disney.wdpro.ma.orion.ui.select_time.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectATimeModule_ProvideCallingClassFactory implements e<String> {
    private final OrionSelectATimeModule module;

    private OrionSelectATimeModule_ProvideCallingClassFactory(OrionSelectATimeModule orionSelectATimeModule) {
        this.module = orionSelectATimeModule;
    }

    public static OrionSelectATimeModule_ProvideCallingClassFactory create(OrionSelectATimeModule orionSelectATimeModule) {
        return new OrionSelectATimeModule_ProvideCallingClassFactory(orionSelectATimeModule);
    }

    public static String provideCallingClass(OrionSelectATimeModule orionSelectATimeModule) {
        return (String) i.e(orionSelectATimeModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
