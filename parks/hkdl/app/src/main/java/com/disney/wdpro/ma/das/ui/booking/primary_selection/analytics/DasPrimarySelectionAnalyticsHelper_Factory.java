package com.disney.wdpro.ma.das.ui.booking.primary_selection.analytics;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasPrimarySelectionAnalyticsHelper_Factory implements e<DasPrimarySelectionAnalyticsHelper> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private DasPrimarySelectionAnalyticsHelper_Factory(j<String> jVar, j<qm.j> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static DasPrimarySelectionAnalyticsHelper_Factory create(j<String> jVar, j<qm.j> jVar2) {
        return new DasPrimarySelectionAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static DasPrimarySelectionAnalyticsHelper newInstance(String str, qm.j jVar) {
        return new DasPrimarySelectionAnalyticsHelper(str, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasPrimarySelectionAnalyticsHelper m105get() {
        return newInstance((String) this.callingClassProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
