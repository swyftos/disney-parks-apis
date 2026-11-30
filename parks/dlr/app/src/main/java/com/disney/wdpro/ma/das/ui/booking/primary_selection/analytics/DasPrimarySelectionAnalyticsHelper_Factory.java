package com.disney.wdpro.ma.das.ui.booking.primary_selection.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasPrimarySelectionAnalyticsHelper_Factory implements e<DasPrimarySelectionAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private DasPrimarySelectionAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static DasPrimarySelectionAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2) {
        return new DasPrimarySelectionAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static DasPrimarySelectionAnalyticsHelper newInstance(String str, k kVar) {
        return new DasPrimarySelectionAnalyticsHelper(str, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasPrimarySelectionAnalyticsHelper m67get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
