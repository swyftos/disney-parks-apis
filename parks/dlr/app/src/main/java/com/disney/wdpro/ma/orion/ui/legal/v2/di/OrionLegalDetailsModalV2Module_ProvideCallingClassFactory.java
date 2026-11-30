package com.disney.wdpro.ma.orion.ui.legal.v2.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLegalDetailsModalV2Module_ProvideCallingClassFactory implements e<String> {
    private final OrionLegalDetailsModalV2Module module;

    private OrionLegalDetailsModalV2Module_ProvideCallingClassFactory(OrionLegalDetailsModalV2Module orionLegalDetailsModalV2Module) {
        this.module = orionLegalDetailsModalV2Module;
    }

    public static OrionLegalDetailsModalV2Module_ProvideCallingClassFactory create(OrionLegalDetailsModalV2Module orionLegalDetailsModalV2Module) {
        return new OrionLegalDetailsModalV2Module_ProvideCallingClassFactory(orionLegalDetailsModalV2Module);
    }

    public static String provideCallingClass(OrionLegalDetailsModalV2Module orionLegalDetailsModalV2Module) {
        return (String) i.e(orionLegalDetailsModalV2Module.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
