package com.disney.wdpro.mmdp.learnmore.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLearnMoreAnalyticsHelper_Factory implements e<MmdpLearnMoreAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private MmdpLearnMoreAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static MmdpLearnMoreAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2) {
        return new MmdpLearnMoreAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static MmdpLearnMoreAnalyticsHelper newInstance(String str, k kVar) {
        return new MmdpLearnMoreAnalyticsHelper(str, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpLearnMoreAnalyticsHelper m208get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
