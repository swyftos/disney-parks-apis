package com.disney.wdpro.ma.orion.ui.confirm.di;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionSelectionConfirmedModule_ProvideCallingClassFactory implements e<String> {
    private final OrionSelectionConfirmedModule module;

    private OrionSelectionConfirmedModule_ProvideCallingClassFactory(OrionSelectionConfirmedModule orionSelectionConfirmedModule) {
        this.module = orionSelectionConfirmedModule;
    }

    public static OrionSelectionConfirmedModule_ProvideCallingClassFactory create(OrionSelectionConfirmedModule orionSelectionConfirmedModule) {
        return new OrionSelectionConfirmedModule_ProvideCallingClassFactory(orionSelectionConfirmedModule);
    }

    public static String provideCallingClass(OrionSelectionConfirmedModule orionSelectionConfirmedModule) {
        return (String) i.e(orionSelectionConfirmedModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
