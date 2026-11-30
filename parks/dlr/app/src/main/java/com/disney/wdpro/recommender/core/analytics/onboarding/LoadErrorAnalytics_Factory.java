package com.disney.wdpro.recommender.core.analytics.onboarding;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class LoadErrorAnalytics_Factory implements e<LoadErrorAnalytics> {
    private final j<k> analyticsHelperProvider;
    private final j<AnalyticsUtils> analyticsUtilsProvider;
    private final j<x> timeProvider;

    private LoadErrorAnalytics_Factory(j<x> jVar, j<AnalyticsUtils> jVar2, j<k> jVar3) {
        this.timeProvider = jVar;
        this.analyticsUtilsProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static LoadErrorAnalytics_Factory create(j<x> jVar, j<AnalyticsUtils> jVar2, j<k> jVar3) {
        return new LoadErrorAnalytics_Factory(jVar, jVar2, jVar3);
    }

    public static LoadErrorAnalytics newInstance(x xVar, AnalyticsUtils analyticsUtils, k kVar) {
        return new LoadErrorAnalytics(xVar, analyticsUtils, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoadErrorAnalytics m66get() {
        return newInstance((x) this.timeProvider.get(), (AnalyticsUtils) this.analyticsUtilsProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
