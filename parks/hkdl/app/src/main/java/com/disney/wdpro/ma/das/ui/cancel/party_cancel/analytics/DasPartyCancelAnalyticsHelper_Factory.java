package com.disney.wdpro.ma.das.ui.cancel.party_cancel.analytics;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasPartyCancelAnalyticsHelper_Factory implements e<DasPartyCancelAnalyticsHelper> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private DasPartyCancelAnalyticsHelper_Factory(j<String> jVar, j<qm.j> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static DasPartyCancelAnalyticsHelper_Factory create(j<String> jVar, j<qm.j> jVar2) {
        return new DasPartyCancelAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static DasPartyCancelAnalyticsHelper newInstance(String str, qm.j jVar) {
        return new DasPartyCancelAnalyticsHelper(str, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasPartyCancelAnalyticsHelper m132get() {
        return newInstance((String) this.callingClassProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
