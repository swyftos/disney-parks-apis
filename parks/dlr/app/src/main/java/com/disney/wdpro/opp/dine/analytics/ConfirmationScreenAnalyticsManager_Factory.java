package com.disney.wdpro.opp.dine.analytics;

import mp.f;
import np.a;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class ConfirmationScreenAnalyticsManager_Factory implements e<ConfirmationScreenAnalyticsManager> {
    private final j<a> appAnalyticsProvider;
    private final j<f> confirmationScreenAnalyticsProvider;

    private ConfirmationScreenAnalyticsManager_Factory(j<f> jVar, j<a> jVar2) {
        this.confirmationScreenAnalyticsProvider = jVar;
        this.appAnalyticsProvider = jVar2;
    }

    public static ConfirmationScreenAnalyticsManager_Factory create(j<f> jVar, j<a> jVar2) {
        return new ConfirmationScreenAnalyticsManager_Factory(jVar, jVar2);
    }

    public static ConfirmationScreenAnalyticsManager newInstance(f fVar, a aVar) {
        return new ConfirmationScreenAnalyticsManager(fVar, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConfirmationScreenAnalyticsManager m985get() {
        return newInstance((f) this.confirmationScreenAnalyticsProvider.get(), (a) this.appAnalyticsProvider.get());
    }
}
