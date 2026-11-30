package com.disney.wdpro.opp.dine.analytics;

import mp.t;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrderDetailScreenAnalyticsManager_Factory implements e<OrderDetailScreenAnalyticsManager> {
    private final j<t> orderDetailScreenAnalyticsProvider;

    private OrderDetailScreenAnalyticsManager_Factory(j<t> jVar) {
        this.orderDetailScreenAnalyticsProvider = jVar;
    }

    public static OrderDetailScreenAnalyticsManager_Factory create(j<t> jVar) {
        return new OrderDetailScreenAnalyticsManager_Factory(jVar);
    }

    public static OrderDetailScreenAnalyticsManager newInstance(t tVar) {
        return new OrderDetailScreenAnalyticsManager(tVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderDetailScreenAnalyticsManager m989get() {
        return newInstance((t) this.orderDetailScreenAnalyticsProvider.get());
    }
}
