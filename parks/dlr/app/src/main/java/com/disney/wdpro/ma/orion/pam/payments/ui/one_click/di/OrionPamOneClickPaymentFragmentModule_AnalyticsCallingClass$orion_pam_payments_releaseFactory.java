package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentFragmentModule_AnalyticsCallingClass$orion_pam_payments_releaseFactory implements e<String> {
    private final OrionPamOneClickPaymentFragmentModule module;

    private OrionPamOneClickPaymentFragmentModule_AnalyticsCallingClass$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule) {
        this.module = orionPamOneClickPaymentFragmentModule;
    }

    public static String analyticsCallingClass$orion_pam_payments_release(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule) {
        return (String) i.e(orionPamOneClickPaymentFragmentModule.analyticsCallingClass$orion_pam_payments_release());
    }

    public static OrionPamOneClickPaymentFragmentModule_AnalyticsCallingClass$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule) {
        return new OrionPamOneClickPaymentFragmentModule_AnalyticsCallingClass$orion_pam_payments_releaseFactory(orionPamOneClickPaymentFragmentModule);
    }

    public String get() {
        return analyticsCallingClass$orion_pam_payments_release(this.module);
    }
}
