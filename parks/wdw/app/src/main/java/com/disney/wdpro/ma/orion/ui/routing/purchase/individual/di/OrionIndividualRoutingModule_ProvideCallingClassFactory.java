package com.disney.wdpro.ma.orion.ui.routing.purchase.individual.di;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionIndividualRoutingModule_ProvideCallingClassFactory implements e<String> {
    private final OrionIndividualRoutingModule module;

    private OrionIndividualRoutingModule_ProvideCallingClassFactory(OrionIndividualRoutingModule orionIndividualRoutingModule) {
        this.module = orionIndividualRoutingModule;
    }

    public static OrionIndividualRoutingModule_ProvideCallingClassFactory create(OrionIndividualRoutingModule orionIndividualRoutingModule) {
        return new OrionIndividualRoutingModule_ProvideCallingClassFactory(orionIndividualRoutingModule);
    }

    public static String provideCallingClass(OrionIndividualRoutingModule orionIndividualRoutingModule) {
        return (String) i.e(orionIndividualRoutingModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
