package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentCheckoutAnalyticsHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentFragmentModule_InjectCheckoutAnalyticsHelper$orion_pam_payments_releaseFactory implements e<OrionPamPaymentCheckoutAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final OrionPamOneClickPaymentFragmentModule module;
    private final j<x> timeProvider;

    private OrionPamOneClickPaymentFragmentModule_InjectCheckoutAnalyticsHelper$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule, j<String> jVar, j<k> jVar2, j<x> jVar3) {
        this.module = orionPamOneClickPaymentFragmentModule;
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static OrionPamOneClickPaymentFragmentModule_InjectCheckoutAnalyticsHelper$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule, j<String> jVar, j<k> jVar2, j<x> jVar3) {
        return new OrionPamOneClickPaymentFragmentModule_InjectCheckoutAnalyticsHelper$orion_pam_payments_releaseFactory(orionPamOneClickPaymentFragmentModule, jVar, jVar2, jVar3);
    }

    public static OrionPamPaymentCheckoutAnalyticsHelper injectCheckoutAnalyticsHelper$orion_pam_payments_release(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule, String str, k kVar, x xVar) {
        return (OrionPamPaymentCheckoutAnalyticsHelper) i.e(orionPamOneClickPaymentFragmentModule.injectCheckoutAnalyticsHelper$orion_pam_payments_release(str, kVar, xVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentCheckoutAnalyticsHelper m160get() {
        return injectCheckoutAnalyticsHelper$orion_pam_payments_release(this.module, (String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get(), (x) this.timeProvider.get());
    }
}
