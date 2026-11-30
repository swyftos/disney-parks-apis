package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusParkSelectFragmentModule_ProvideCallingClassFactory implements e<String> {
    private final OrionGeniePlusParkSelectFragmentModule module;

    private OrionGeniePlusParkSelectFragmentModule_ProvideCallingClassFactory(OrionGeniePlusParkSelectFragmentModule orionGeniePlusParkSelectFragmentModule) {
        this.module = orionGeniePlusParkSelectFragmentModule;
    }

    public static OrionGeniePlusParkSelectFragmentModule_ProvideCallingClassFactory create(OrionGeniePlusParkSelectFragmentModule orionGeniePlusParkSelectFragmentModule) {
        return new OrionGeniePlusParkSelectFragmentModule_ProvideCallingClassFactory(orionGeniePlusParkSelectFragmentModule);
    }

    public static String provideCallingClass(OrionGeniePlusParkSelectFragmentModule orionGeniePlusParkSelectFragmentModule) {
        return (String) i.e(orionGeniePlusParkSelectFragmentModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
