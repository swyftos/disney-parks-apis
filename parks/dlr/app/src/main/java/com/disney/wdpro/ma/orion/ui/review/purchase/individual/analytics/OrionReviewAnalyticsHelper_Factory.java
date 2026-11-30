package com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewAnalyticsHelper_Factory implements e<OrionReviewAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final j<MAAnalyticsSearchDataFactory> dataFactoryProvider;
    private final j<x> timeProvider;

    private OrionReviewAnalyticsHelper_Factory(j<String> jVar, j<MAAnalyticsSearchDataFactory> jVar2, j<x> jVar3, j<k> jVar4) {
        this.callingClassProvider = jVar;
        this.dataFactoryProvider = jVar2;
        this.timeProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
    }

    public static OrionReviewAnalyticsHelper_Factory create(j<String> jVar, j<MAAnalyticsSearchDataFactory> jVar2, j<x> jVar3, j<k> jVar4) {
        return new OrionReviewAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionReviewAnalyticsHelper newInstance(String str, MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, x xVar, k kVar) {
        return new OrionReviewAnalyticsHelper(str, mAAnalyticsSearchDataFactory, xVar, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionReviewAnalyticsHelper m893get() {
        return newInstance((String) this.callingClassProvider.get(), (MAAnalyticsSearchDataFactory) this.dataFactoryProvider.get(), (x) this.timeProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
