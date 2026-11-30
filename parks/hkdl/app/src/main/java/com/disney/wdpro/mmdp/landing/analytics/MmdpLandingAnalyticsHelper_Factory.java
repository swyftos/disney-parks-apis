package com.disney.wdpro.mmdp.landing.analytics;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpLandingAnalyticsHelper_Factory implements e<MmdpLandingAnalyticsHelper> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private MmdpLandingAnalyticsHelper_Factory(j<qm.j> jVar, j<String> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.callingClassProvider = jVar2;
    }

    public static MmdpLandingAnalyticsHelper_Factory create(j<qm.j> jVar, j<String> jVar2) {
        return new MmdpLandingAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static MmdpLandingAnalyticsHelper newInstance(qm.j jVar, String str) {
        return new MmdpLandingAnalyticsHelper(jVar, str);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpLandingAnalyticsHelper m190get() {
        return newInstance((qm.j) this.analyticsHelperProvider.get(), (String) this.callingClassProvider.get());
    }
}
