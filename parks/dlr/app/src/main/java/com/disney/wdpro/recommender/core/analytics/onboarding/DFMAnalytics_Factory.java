package com.disney.wdpro.recommender.core.analytics.onboarding;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class DFMAnalytics_Factory implements e<DFMAnalytics> {
    private final j<k> analyticsHelperProvider;

    private DFMAnalytics_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static DFMAnalytics_Factory create(j<k> jVar) {
        return new DFMAnalytics_Factory(jVar);
    }

    public static DFMAnalytics newInstance(k kVar) {
        return new DFMAnalytics(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DFMAnalytics m58get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
