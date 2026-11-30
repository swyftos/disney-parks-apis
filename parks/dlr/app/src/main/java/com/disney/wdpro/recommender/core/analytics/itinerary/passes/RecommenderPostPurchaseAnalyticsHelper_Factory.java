package com.disney.wdpro.recommender.core.analytics.itinerary.passes;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPostPurchaseAnalyticsHelper_Factory implements e<RecommenderPostPurchaseAnalyticsHelper> {
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<x> timeProvider;

    private RecommenderPostPurchaseAnalyticsHelper_Factory(j<DateTimeUtils> jVar, j<x> jVar2) {
        this.dateTimeUtilsProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static RecommenderPostPurchaseAnalyticsHelper_Factory create(j<DateTimeUtils> jVar, j<x> jVar2) {
        return new RecommenderPostPurchaseAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static RecommenderPostPurchaseAnalyticsHelper newInstance(DateTimeUtils dateTimeUtils, x xVar) {
        return new RecommenderPostPurchaseAnalyticsHelper(dateTimeUtils, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPostPurchaseAnalyticsHelper m55get() {
        return newInstance((DateTimeUtils) this.dateTimeUtilsProvider.get(), (x) this.timeProvider.get());
    }
}
