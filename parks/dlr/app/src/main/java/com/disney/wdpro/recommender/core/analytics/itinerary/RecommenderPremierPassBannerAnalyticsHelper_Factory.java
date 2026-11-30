package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPremierPassBannerAnalyticsHelper_Factory implements e<RecommenderPremierPassBannerAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<x> timeProvider;

    private RecommenderPremierPassBannerAnalyticsHelper_Factory(j<k> jVar, j<x> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static RecommenderPremierPassBannerAnalyticsHelper_Factory create(j<k> jVar, j<x> jVar2) {
        return new RecommenderPremierPassBannerAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static RecommenderPremierPassBannerAnalyticsHelper newInstance(k kVar, x xVar) {
        return new RecommenderPremierPassBannerAnalyticsHelper(kVar, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPremierPassBannerAnalyticsHelper m51get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (x) this.timeProvider.get());
    }
}
