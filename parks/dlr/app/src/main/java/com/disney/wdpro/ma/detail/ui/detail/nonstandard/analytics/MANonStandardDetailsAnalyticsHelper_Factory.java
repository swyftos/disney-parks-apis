package com.disney.wdpro.ma.detail.ui.detail.nonstandard.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MANonStandardDetailsAnalyticsHelper_Factory implements e<MANonStandardDetailsAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final j<x> timeProvider;

    private MANonStandardDetailsAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2, j<x> jVar3) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static MANonStandardDetailsAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2, j<x> jVar3) {
        return new MANonStandardDetailsAnalyticsHelper_Factory(jVar, jVar2, jVar3);
    }

    public static MANonStandardDetailsAnalyticsHelper newInstance(String str, k kVar, x xVar) {
        return new MANonStandardDetailsAnalyticsHelper(str, kVar, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANonStandardDetailsAnalyticsHelper m119get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get(), (x) this.timeProvider.get());
    }
}
