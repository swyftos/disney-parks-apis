package com.disney.wdpro.mmdp.allset.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpAllSetAnalyticsHelper_Factory implements e<MmdpAllSetAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private MmdpAllSetAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static MmdpAllSetAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2) {
        return new MmdpAllSetAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static MmdpAllSetAnalyticsHelper newInstance(String str, k kVar) {
        return new MmdpAllSetAnalyticsHelper(str, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpAllSetAnalyticsHelper m2get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
