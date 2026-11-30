package com.disney.wdpro.dinecheckin.analytics.managers;

import jm0.e;
import jm0.j;
import yp.a;

/* JADX INFO: loaded from: classes36.dex */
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
