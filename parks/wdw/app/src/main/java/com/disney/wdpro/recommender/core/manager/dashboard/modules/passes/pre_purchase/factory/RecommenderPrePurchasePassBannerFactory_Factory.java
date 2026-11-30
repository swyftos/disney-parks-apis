package com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.factory;

import com.disney.wdpro.recommender.core.analytics.itinerary.passes.RecommenderPrePurchaseAnalyticsHelper;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderPrePurchasePassBannerFactory_Factory implements e<RecommenderPrePurchasePassBannerFactory> {
    private final j<RecommenderPrePurchaseAnalyticsHelper> prePurchaseAnalyticsHelperProvider;

    private RecommenderPrePurchasePassBannerFactory_Factory(j<RecommenderPrePurchaseAnalyticsHelper> jVar) {
        this.prePurchaseAnalyticsHelperProvider = jVar;
    }

    public static RecommenderPrePurchasePassBannerFactory_Factory create(j<RecommenderPrePurchaseAnalyticsHelper> jVar) {
        return new RecommenderPrePurchasePassBannerFactory_Factory(jVar);
    }

    public static RecommenderPrePurchasePassBannerFactory newInstance(RecommenderPrePurchaseAnalyticsHelper recommenderPrePurchaseAnalyticsHelper) {
        return new RecommenderPrePurchasePassBannerFactory(recommenderPrePurchaseAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPrePurchasePassBannerFactory m147get() {
        return newInstance((RecommenderPrePurchaseAnalyticsHelper) this.prePurchaseAnalyticsHelperProvider.get());
    }
}
