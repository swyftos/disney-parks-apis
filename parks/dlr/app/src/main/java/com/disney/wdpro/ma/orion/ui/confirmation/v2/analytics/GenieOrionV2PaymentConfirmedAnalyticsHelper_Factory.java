package com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class GenieOrionV2PaymentConfirmedAnalyticsHelper_Factory implements e<GenieOrionV2PaymentConfirmedAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final j<MAAnalyticsSearchDataFactory> dataFactoryProvider;
    private final j<x> timeProvider;

    private GenieOrionV2PaymentConfirmedAnalyticsHelper_Factory(j<String> jVar, j<MAAnalyticsSearchDataFactory> jVar2, j<k> jVar3, j<x> jVar4) {
        this.callingClassProvider = jVar;
        this.dataFactoryProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.timeProvider = jVar4;
    }

    public static GenieOrionV2PaymentConfirmedAnalyticsHelper_Factory create(j<String> jVar, j<MAAnalyticsSearchDataFactory> jVar2, j<k> jVar3, j<x> jVar4) {
        return new GenieOrionV2PaymentConfirmedAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static GenieOrionV2PaymentConfirmedAnalyticsHelper newInstance(String str, MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, k kVar, x xVar) {
        return new GenieOrionV2PaymentConfirmedAnalyticsHelper(str, mAAnalyticsSearchDataFactory, kVar, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GenieOrionV2PaymentConfirmedAnalyticsHelper m91get() {
        return newInstance((String) this.callingClassProvider.get(), (MAAnalyticsSearchDataFactory) this.dataFactoryProvider.get(), (k) this.analyticsHelperProvider.get(), (x) this.timeProvider.get());
    }
}
