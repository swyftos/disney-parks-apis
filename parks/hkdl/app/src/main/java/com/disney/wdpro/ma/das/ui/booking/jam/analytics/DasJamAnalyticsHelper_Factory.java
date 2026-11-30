package com.disney.wdpro.ma.das.ui.booking.jam.analytics;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasJamAnalyticsHelper_Factory implements e<DasJamAnalyticsHelper> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private DasJamAnalyticsHelper_Factory(j<String> jVar, j<qm.j> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static DasJamAnalyticsHelper_Factory create(j<String> jVar, j<qm.j> jVar2) {
        return new DasJamAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static DasJamAnalyticsHelper newInstance(String str, qm.j jVar) {
        return new DasJamAnalyticsHelper(str, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasJamAnalyticsHelper m67get() {
        return newInstance((String) this.callingClassProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
