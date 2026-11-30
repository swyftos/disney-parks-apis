package com.disney.wdpro.mmdp.allset.analytics;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpAllSetAnalyticsHelper_Factory implements e<MmdpAllSetAnalyticsHelper> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private MmdpAllSetAnalyticsHelper_Factory(j<String> jVar, j<qm.j> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static MmdpAllSetAnalyticsHelper_Factory create(j<String> jVar, j<qm.j> jVar2) {
        return new MmdpAllSetAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static MmdpAllSetAnalyticsHelper newInstance(String str, qm.j jVar) {
        return new MmdpAllSetAnalyticsHelper(str, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpAllSetAnalyticsHelper m2get() {
        return newInstance((String) this.callingClassProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
