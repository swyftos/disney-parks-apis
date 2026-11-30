package com.disney.wdpro.ma.orion.ui.pam.jam.di;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionPamJamPurchaseFragmentModule_ProvideCallingClassFactory implements e<String> {
    private final OrionPamJamPurchaseFragmentModule module;

    private OrionPamJamPurchaseFragmentModule_ProvideCallingClassFactory(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule) {
        this.module = orionPamJamPurchaseFragmentModule;
    }

    public static OrionPamJamPurchaseFragmentModule_ProvideCallingClassFactory create(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule) {
        return new OrionPamJamPurchaseFragmentModule_ProvideCallingClassFactory(orionPamJamPurchaseFragmentModule);
    }

    public static String provideCallingClass(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule) {
        return (String) i.e(orionPamJamPurchaseFragmentModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
