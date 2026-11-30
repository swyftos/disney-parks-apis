package com.disney.wdpro.ma.orion.ui.legal.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLegalDetailsAnalyticsHelper_Factory implements e<OrionLegalDetailsAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private OrionLegalDetailsAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static OrionLegalDetailsAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2) {
        return new OrionLegalDetailsAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static OrionLegalDetailsAnalyticsHelper newInstance(String str, k kVar) {
        return new OrionLegalDetailsAnalyticsHelper(str, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsAnalyticsHelper m460get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
