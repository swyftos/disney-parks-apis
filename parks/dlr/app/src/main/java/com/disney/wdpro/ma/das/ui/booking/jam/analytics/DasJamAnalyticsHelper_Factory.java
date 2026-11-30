package com.disney.wdpro.ma.das.ui.booking.jam.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasJamAnalyticsHelper_Factory implements e<DasJamAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private DasJamAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static DasJamAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2) {
        return new DasJamAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static DasJamAnalyticsHelper newInstance(String str, k kVar) {
        return new DasJamAnalyticsHelper(str, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasJamAnalyticsHelper m29get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
