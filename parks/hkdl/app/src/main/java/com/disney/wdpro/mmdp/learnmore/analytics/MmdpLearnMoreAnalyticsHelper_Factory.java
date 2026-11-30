package com.disney.wdpro.mmdp.learnmore.analytics;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpLearnMoreAnalyticsHelper_Factory implements e<MmdpLearnMoreAnalyticsHelper> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private MmdpLearnMoreAnalyticsHelper_Factory(j<String> jVar, j<qm.j> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static MmdpLearnMoreAnalyticsHelper_Factory create(j<String> jVar, j<qm.j> jVar2) {
        return new MmdpLearnMoreAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static MmdpLearnMoreAnalyticsHelper newInstance(String str, qm.j jVar) {
        return new MmdpLearnMoreAnalyticsHelper(str, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpLearnMoreAnalyticsHelper m208get() {
        return newInstance((String) this.callingClassProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
