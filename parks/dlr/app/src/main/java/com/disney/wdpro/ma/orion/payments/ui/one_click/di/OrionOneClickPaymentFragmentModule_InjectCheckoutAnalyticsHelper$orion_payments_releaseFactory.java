package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentCheckoutAnalyticsHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentFragmentModule_InjectCheckoutAnalyticsHelper$orion_payments_releaseFactory implements e<OrionPaymentCheckoutAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final OrionOneClickPaymentFragmentModule module;
    private final j<x> timeProvider;

    private OrionOneClickPaymentFragmentModule_InjectCheckoutAnalyticsHelper$orion_payments_releaseFactory(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule, j<String> jVar, j<k> jVar2, j<x> jVar3) {
        this.module = orionOneClickPaymentFragmentModule;
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static OrionOneClickPaymentFragmentModule_InjectCheckoutAnalyticsHelper$orion_payments_releaseFactory create(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule, j<String> jVar, j<k> jVar2, j<x> jVar3) {
        return new OrionOneClickPaymentFragmentModule_InjectCheckoutAnalyticsHelper$orion_payments_releaseFactory(orionOneClickPaymentFragmentModule, jVar, jVar2, jVar3);
    }

    public static OrionPaymentCheckoutAnalyticsHelper injectCheckoutAnalyticsHelper$orion_payments_release(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule, String str, k kVar, x xVar) {
        return (OrionPaymentCheckoutAnalyticsHelper) i.e(orionOneClickPaymentFragmentModule.injectCheckoutAnalyticsHelper$orion_payments_release(str, kVar, xVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentCheckoutAnalyticsHelper m38get() {
        return injectCheckoutAnalyticsHelper$orion_payments_release(this.module, (String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get(), (x) this.timeProvider.get());
    }
}
