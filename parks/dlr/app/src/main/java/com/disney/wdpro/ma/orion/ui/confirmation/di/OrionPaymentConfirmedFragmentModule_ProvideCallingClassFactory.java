package com.disney.wdpro.ma.orion.ui.confirmation.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentConfirmedFragmentModule_ProvideCallingClassFactory implements e<String> {
    private final OrionPaymentConfirmedFragmentModule module;

    private OrionPaymentConfirmedFragmentModule_ProvideCallingClassFactory(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule) {
        this.module = orionPaymentConfirmedFragmentModule;
    }

    public static OrionPaymentConfirmedFragmentModule_ProvideCallingClassFactory create(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule) {
        return new OrionPaymentConfirmedFragmentModule_ProvideCallingClassFactory(orionPaymentConfirmedFragmentModule);
    }

    public static String provideCallingClass(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule) {
        return (String) i.e(orionPaymentConfirmedFragmentModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
