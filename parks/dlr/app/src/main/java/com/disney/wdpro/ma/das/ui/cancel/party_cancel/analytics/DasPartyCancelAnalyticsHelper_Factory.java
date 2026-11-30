package com.disney.wdpro.ma.das.ui.cancel.party_cancel.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasPartyCancelAnalyticsHelper_Factory implements e<DasPartyCancelAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private DasPartyCancelAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static DasPartyCancelAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2) {
        return new DasPartyCancelAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static DasPartyCancelAnalyticsHelper newInstance(String str, k kVar) {
        return new DasPartyCancelAnalyticsHelper(str, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasPartyCancelAnalyticsHelper m94get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
