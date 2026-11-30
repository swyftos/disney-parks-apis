package com.disney.wdpro.recommender.core.analytics.onboarding;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class DateAndParkAnalytics_Factory implements e<DateAndParkAnalytics> {
    private final j<k> analyticsHelperProvider;
    private final j<AnalyticsUtils> analyticsUtilsProvider;
    private final j<x> timeProvider;

    private DateAndParkAnalytics_Factory(j<x> jVar, j<AnalyticsUtils> jVar2, j<k> jVar3) {
        this.timeProvider = jVar;
        this.analyticsUtilsProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static DateAndParkAnalytics_Factory create(j<x> jVar, j<AnalyticsUtils> jVar2, j<k> jVar3) {
        return new DateAndParkAnalytics_Factory(jVar, jVar2, jVar3);
    }

    public static DateAndParkAnalytics newInstance(x xVar, AnalyticsUtils analyticsUtils, k kVar) {
        return new DateAndParkAnalytics(xVar, analyticsUtils, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DateAndParkAnalytics m59get() {
        return newInstance((x) this.timeProvider.get(), (AnalyticsUtils) this.analyticsUtilsProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
