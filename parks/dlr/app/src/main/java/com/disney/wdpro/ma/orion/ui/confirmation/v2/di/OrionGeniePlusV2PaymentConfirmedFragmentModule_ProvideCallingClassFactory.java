package com.disney.wdpro.ma.orion.ui.confirmation.v2.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideCallingClassFactory implements e<String> {
    private final OrionGeniePlusV2PaymentConfirmedFragmentModule module;

    private OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideCallingClassFactory(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule) {
        this.module = orionGeniePlusV2PaymentConfirmedFragmentModule;
    }

    public static OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideCallingClassFactory create(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule) {
        return new OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideCallingClassFactory(orionGeniePlusV2PaymentConfirmedFragmentModule);
    }

    public static String provideCallingClass(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule) {
        return (String) i.e(orionGeniePlusV2PaymentConfirmedFragmentModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
