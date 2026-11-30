package com.disney.wdpro.ma.das.ui.booking.review_confirm.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasReviewConfirmAnalyticsHelper_Factory implements e<DasReviewConfirmAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private DasReviewConfirmAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static DasReviewConfirmAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2) {
        return new DasReviewConfirmAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static DasReviewConfirmAnalyticsHelper newInstance(String str, k kVar) {
        return new DasReviewConfirmAnalyticsHelper(str, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasReviewConfirmAnalyticsHelper m82get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
