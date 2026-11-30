package com.disney.wdpro.opp.dine.analytics;

import mp.a;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class ArrivalWindowErrorAnalyticsManager_Factory implements e<ArrivalWindowErrorAnalyticsManager> {
    private final j<a> arrivalWindowsErrorAnalyticsProvider;

    private ArrivalWindowErrorAnalyticsManager_Factory(j<a> jVar) {
        this.arrivalWindowsErrorAnalyticsProvider = jVar;
    }

    public static ArrivalWindowErrorAnalyticsManager_Factory create(j<a> jVar) {
        return new ArrivalWindowErrorAnalyticsManager_Factory(jVar);
    }

    public static ArrivalWindowErrorAnalyticsManager newInstance(a aVar) {
        return new ArrivalWindowErrorAnalyticsManager(aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ArrivalWindowErrorAnalyticsManager m983get() {
        return newInstance((a) this.arrivalWindowsErrorAnalyticsProvider.get());
    }
}
