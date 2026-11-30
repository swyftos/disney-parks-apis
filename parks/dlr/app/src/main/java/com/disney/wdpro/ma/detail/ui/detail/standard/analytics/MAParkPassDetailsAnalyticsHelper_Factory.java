package com.disney.wdpro.ma.detail.ui.detail.standard.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MAParkPassDetailsAnalyticsHelper_Factory implements e<MAParkPassDetailsAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final j<x> timeProvider;

    private MAParkPassDetailsAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2, j<x> jVar3) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static MAParkPassDetailsAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2, j<x> jVar3) {
        return new MAParkPassDetailsAnalyticsHelper_Factory(jVar, jVar2, jVar3);
    }

    public static MAParkPassDetailsAnalyticsHelper newInstance(String str, k kVar, x xVar) {
        return new MAParkPassDetailsAnalyticsHelper(str, kVar, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAParkPassDetailsAnalyticsHelper m141get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get(), (x) this.timeProvider.get());
    }
}
