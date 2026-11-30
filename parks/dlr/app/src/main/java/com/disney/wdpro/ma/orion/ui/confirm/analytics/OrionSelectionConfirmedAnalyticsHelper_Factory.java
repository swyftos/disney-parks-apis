package com.disney.wdpro.ma.orion.ui.confirm.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionConfirmedAnalyticsHelper_Factory implements e<OrionSelectionConfirmedAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final j<MAAnalyticsSearchDataFactory> dataFactoryProvider;
    private final j<x> timeProvider;

    private OrionSelectionConfirmedAnalyticsHelper_Factory(j<String> jVar, j<x> jVar2, j<MAAnalyticsSearchDataFactory> jVar3, j<k> jVar4) {
        this.callingClassProvider = jVar;
        this.timeProvider = jVar2;
        this.dataFactoryProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
    }

    public static OrionSelectionConfirmedAnalyticsHelper_Factory create(j<String> jVar, j<x> jVar2, j<MAAnalyticsSearchDataFactory> jVar3, j<k> jVar4) {
        return new OrionSelectionConfirmedAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionSelectionConfirmedAnalyticsHelper newInstance(String str, x xVar, MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, k kVar) {
        return new OrionSelectionConfirmedAnalyticsHelper(str, xVar, mAAnalyticsSearchDataFactory, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectionConfirmedAnalyticsHelper m61get() {
        return newInstance((String) this.callingClassProvider.get(), (x) this.timeProvider.get(), (MAAnalyticsSearchDataFactory) this.dataFactoryProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
