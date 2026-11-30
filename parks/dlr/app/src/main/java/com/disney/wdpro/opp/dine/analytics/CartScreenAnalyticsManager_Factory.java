package com.disney.wdpro.opp.dine.analytics;

import mp.c;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class CartScreenAnalyticsManager_Factory implements e<CartScreenAnalyticsManager> {
    private final j<c> cartScreenAnalyticsProvider;

    private CartScreenAnalyticsManager_Factory(j<c> jVar) {
        this.cartScreenAnalyticsProvider = jVar;
    }

    public static CartScreenAnalyticsManager_Factory create(j<c> jVar) {
        return new CartScreenAnalyticsManager_Factory(jVar);
    }

    public static CartScreenAnalyticsManager newInstance(c cVar) {
        return new CartScreenAnalyticsManager(cVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CartScreenAnalyticsManager m984get() {
        return newInstance((c) this.cartScreenAnalyticsProvider.get());
    }
}
