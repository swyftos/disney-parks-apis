package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusPurchaseReviewAnalyticsHelper_Factory implements e<OrionGeniePlusPurchaseReviewAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final j<x> timeProvider;

    private OrionGeniePlusPurchaseReviewAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2, j<x> jVar3) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static OrionGeniePlusPurchaseReviewAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2, j<x> jVar3) {
        return new OrionGeniePlusPurchaseReviewAnalyticsHelper_Factory(jVar, jVar2, jVar3);
    }

    public static OrionGeniePlusPurchaseReviewAnalyticsHelper newInstance(String str, k kVar, x xVar) {
        return new OrionGeniePlusPurchaseReviewAnalyticsHelper(str, kVar, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusPurchaseReviewAnalyticsHelper m849get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get(), (x) this.timeProvider.get());
    }
}
