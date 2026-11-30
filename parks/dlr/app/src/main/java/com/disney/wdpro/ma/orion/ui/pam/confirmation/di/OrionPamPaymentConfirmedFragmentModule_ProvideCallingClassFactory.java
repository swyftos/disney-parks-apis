package com.disney.wdpro.ma.orion.ui.pam.confirmation.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentConfirmedFragmentModule_ProvideCallingClassFactory implements e<String> {
    private final OrionPamPaymentConfirmedFragmentModule module;

    private OrionPamPaymentConfirmedFragmentModule_ProvideCallingClassFactory(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule) {
        this.module = orionPamPaymentConfirmedFragmentModule;
    }

    public static OrionPamPaymentConfirmedFragmentModule_ProvideCallingClassFactory create(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule) {
        return new OrionPamPaymentConfirmedFragmentModule_ProvideCallingClassFactory(orionPamPaymentConfirmedFragmentModule);
    }

    public static String provideCallingClass(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule) {
        return (String) i.e(orionPamPaymentConfirmedFragmentModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
