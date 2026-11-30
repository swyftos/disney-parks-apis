package com.disney.wdpro.recommender.core.analytics.itinerary.passes;

import jm0.e;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderPrePurchaseAnalyticsHelper_Factory implements e<RecommenderPrePurchaseAnalyticsHelper> {

    private static final class InstanceHolder {
        static final RecommenderPrePurchaseAnalyticsHelper_Factory INSTANCE = new RecommenderPrePurchaseAnalyticsHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderPrePurchaseAnalyticsHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderPrePurchaseAnalyticsHelper newInstance() {
        return new RecommenderPrePurchaseAnalyticsHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPrePurchaseAnalyticsHelper m56get() {
        return newInstance();
    }
}
