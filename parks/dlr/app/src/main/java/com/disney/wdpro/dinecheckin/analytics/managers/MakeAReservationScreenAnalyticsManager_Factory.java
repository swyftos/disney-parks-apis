package com.disney.wdpro.dinecheckin.analytics.managers;

import ip.a;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class MakeAReservationScreenAnalyticsManager_Factory implements e<MakeAReservationScreenAnalyticsManager> {
    private final j<a> makeAReservationScreenAnalyticsProvider;

    private MakeAReservationScreenAnalyticsManager_Factory(j<a> jVar) {
        this.makeAReservationScreenAnalyticsProvider = jVar;
    }

    public static MakeAReservationScreenAnalyticsManager_Factory create(j<a> jVar) {
        return new MakeAReservationScreenAnalyticsManager_Factory(jVar);
    }

    public static MakeAReservationScreenAnalyticsManager newInstance(a aVar) {
        return new MakeAReservationScreenAnalyticsManager(aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MakeAReservationScreenAnalyticsManager m5get() {
        return newInstance((a) this.makeAReservationScreenAnalyticsProvider.get());
    }
}
