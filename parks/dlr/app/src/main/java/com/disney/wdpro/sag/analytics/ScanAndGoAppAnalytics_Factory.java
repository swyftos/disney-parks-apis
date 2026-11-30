package com.disney.wdpro.sag.analytics;

import np.a;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoAppAnalytics_Factory implements e<ScanAndGoAppAnalytics> {
    private final j<a> appAnalyticsProvider;

    private ScanAndGoAppAnalytics_Factory(j<a> jVar) {
        this.appAnalyticsProvider = jVar;
    }

    public static ScanAndGoAppAnalytics_Factory create(j<a> jVar) {
        return new ScanAndGoAppAnalytics_Factory(jVar);
    }

    public static ScanAndGoAppAnalytics newInstance(a aVar) {
        return new ScanAndGoAppAnalytics(aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoAppAnalytics m101get() {
        return newInstance((a) this.appAnalyticsProvider.get());
    }
}
