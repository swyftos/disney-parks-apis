package com.disney.wdpro.mmdp.landing.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLandingAnalyticsHelper_Factory implements e<MmdpLandingAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private MmdpLandingAnalyticsHelper_Factory(j<k> jVar, j<String> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.callingClassProvider = jVar2;
    }

    public static MmdpLandingAnalyticsHelper_Factory create(j<k> jVar, j<String> jVar2) {
        return new MmdpLandingAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static MmdpLandingAnalyticsHelper newInstance(k kVar, String str) {
        return new MmdpLandingAnalyticsHelper(kVar, str);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpLandingAnalyticsHelper m190get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (String) this.callingClassProvider.get());
    }
}
