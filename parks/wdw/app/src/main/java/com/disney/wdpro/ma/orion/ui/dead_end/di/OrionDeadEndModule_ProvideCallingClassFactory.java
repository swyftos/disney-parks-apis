package com.disney.wdpro.ma.orion.ui.dead_end.di;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionDeadEndModule_ProvideCallingClassFactory implements e<String> {
    private final OrionDeadEndModule module;

    private OrionDeadEndModule_ProvideCallingClassFactory(OrionDeadEndModule orionDeadEndModule) {
        this.module = orionDeadEndModule;
    }

    public static OrionDeadEndModule_ProvideCallingClassFactory create(OrionDeadEndModule orionDeadEndModule) {
        return new OrionDeadEndModule_ProvideCallingClassFactory(orionDeadEndModule);
    }

    public static String provideCallingClass(OrionDeadEndModule orionDeadEndModule) {
        return (String) i.e(orionDeadEndModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
