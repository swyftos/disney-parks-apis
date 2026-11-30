package com.disney.wdpro.recommender.core.analytics;

import com.disney.wdpro.analytics.k;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes25.dex */
public final class GlobalAnalytics_Factory implements e<GlobalAnalytics> {
    private final j<k> analyticsHelperProvider;

    private GlobalAnalytics_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static GlobalAnalytics_Factory create(j<k> jVar) {
        return new GlobalAnalytics_Factory(jVar);
    }

    public static GlobalAnalytics newInstance(k kVar) {
        return new GlobalAnalytics(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GlobalAnalytics m43get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
