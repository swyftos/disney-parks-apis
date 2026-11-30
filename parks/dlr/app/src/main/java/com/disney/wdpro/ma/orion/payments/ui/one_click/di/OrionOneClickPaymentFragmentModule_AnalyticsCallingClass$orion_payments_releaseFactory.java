package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentFragmentModule_AnalyticsCallingClass$orion_payments_releaseFactory implements e<String> {
    private final OrionOneClickPaymentFragmentModule module;

    private OrionOneClickPaymentFragmentModule_AnalyticsCallingClass$orion_payments_releaseFactory(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule) {
        this.module = orionOneClickPaymentFragmentModule;
    }

    public static String analyticsCallingClass$orion_payments_release(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule) {
        return (String) i.e(orionOneClickPaymentFragmentModule.analyticsCallingClass$orion_payments_release());
    }

    public static OrionOneClickPaymentFragmentModule_AnalyticsCallingClass$orion_payments_releaseFactory create(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule) {
        return new OrionOneClickPaymentFragmentModule_AnalyticsCallingClass$orion_payments_releaseFactory(orionOneClickPaymentFragmentModule);
    }

    public String get() {
        return analyticsCallingClass$orion_payments_release(this.module);
    }
}
