package com.disney.wdpro.opp.dine.analytics;

import mp.r;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OfferDetailsScreenAnalyticsManager_Factory implements e<OfferDetailsScreenAnalyticsManager> {
    private final j<r> offerDetailsScreenAnalyticsProvider;

    private OfferDetailsScreenAnalyticsManager_Factory(j<r> jVar) {
        this.offerDetailsScreenAnalyticsProvider = jVar;
    }

    public static OfferDetailsScreenAnalyticsManager_Factory create(j<r> jVar) {
        return new OfferDetailsScreenAnalyticsManager_Factory(jVar);
    }

    public static OfferDetailsScreenAnalyticsManager newInstance(r rVar) {
        return new OfferDetailsScreenAnalyticsManager(rVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OfferDetailsScreenAnalyticsManager m988get() {
        return newInstance((r) this.offerDetailsScreenAnalyticsProvider.get());
    }
}
