package com.disney.wdpro.ma.orion.ui.dead_end.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDeadEndAnalyticsHelper_Factory implements e<OrionDeadEndAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private OrionDeadEndAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static OrionDeadEndAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2) {
        return new OrionDeadEndAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static OrionDeadEndAnalyticsHelper newInstance(String str, k kVar) {
        return new OrionDeadEndAnalyticsHelper(str, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDeadEndAnalyticsHelper m182get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
