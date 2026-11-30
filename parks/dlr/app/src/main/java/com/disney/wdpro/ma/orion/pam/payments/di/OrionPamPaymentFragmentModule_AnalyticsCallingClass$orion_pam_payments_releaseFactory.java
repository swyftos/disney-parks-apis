package com.disney.wdpro.ma.orion.pam.payments.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamPaymentFragmentModule_AnalyticsCallingClass$orion_pam_payments_releaseFactory implements e<String> {
    private final OrionPamPaymentFragmentModule module;

    private OrionPamPaymentFragmentModule_AnalyticsCallingClass$orion_pam_payments_releaseFactory(OrionPamPaymentFragmentModule orionPamPaymentFragmentModule) {
        this.module = orionPamPaymentFragmentModule;
    }

    public static String analyticsCallingClass$orion_pam_payments_release(OrionPamPaymentFragmentModule orionPamPaymentFragmentModule) {
        return (String) i.e(orionPamPaymentFragmentModule.analyticsCallingClass$orion_pam_payments_release());
    }

    public static OrionPamPaymentFragmentModule_AnalyticsCallingClass$orion_pam_payments_releaseFactory create(OrionPamPaymentFragmentModule orionPamPaymentFragmentModule) {
        return new OrionPamPaymentFragmentModule_AnalyticsCallingClass$orion_pam_payments_releaseFactory(orionPamPaymentFragmentModule);
    }

    public String get() {
        return analyticsCallingClass$orion_pam_payments_release(this.module);
    }
}
