package com.disney.wdpro.ma.das.ui.booking.review_confirm.analytics;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasReviewConfirmAnalyticsHelper_Factory implements e<DasReviewConfirmAnalyticsHelper> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private DasReviewConfirmAnalyticsHelper_Factory(j<String> jVar, j<qm.j> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static DasReviewConfirmAnalyticsHelper_Factory create(j<String> jVar, j<qm.j> jVar2) {
        return new DasReviewConfirmAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static DasReviewConfirmAnalyticsHelper newInstance(String str, qm.j jVar) {
        return new DasReviewConfirmAnalyticsHelper(str, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasReviewConfirmAnalyticsHelper m120get() {
        return newInstance((String) this.callingClassProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
