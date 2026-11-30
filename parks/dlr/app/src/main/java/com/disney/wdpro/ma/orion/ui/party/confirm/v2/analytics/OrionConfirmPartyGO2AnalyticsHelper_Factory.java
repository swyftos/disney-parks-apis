package com.disney.wdpro.ma.orion.ui.party.confirm.v2.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionConfirmPartyGO2AnalyticsHelper_Factory implements e<OrionConfirmPartyGO2AnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<MAAnalyticsSearchDataFactory> analyticsSearchDataFactoryProvider;
    private final j<String> callingClassProvider;
    private final j<x> timeProvider;

    private OrionConfirmPartyGO2AnalyticsHelper_Factory(j<k> jVar, j<String> jVar2, j<MAAnalyticsSearchDataFactory> jVar3, j<x> jVar4) {
        this.analyticsHelperProvider = jVar;
        this.callingClassProvider = jVar2;
        this.analyticsSearchDataFactoryProvider = jVar3;
        this.timeProvider = jVar4;
    }

    public static OrionConfirmPartyGO2AnalyticsHelper_Factory create(j<k> jVar, j<String> jVar2, j<MAAnalyticsSearchDataFactory> jVar3, j<x> jVar4) {
        return new OrionConfirmPartyGO2AnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionConfirmPartyGO2AnalyticsHelper newInstance(k kVar, String str, MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, x xVar) {
        return new OrionConfirmPartyGO2AnalyticsHelper(kVar, str, mAAnalyticsSearchDataFactory, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionConfirmPartyGO2AnalyticsHelper m692get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (String) this.callingClassProvider.get(), (MAAnalyticsSearchDataFactory) this.analyticsSearchDataFactoryProvider.get(), (x) this.timeProvider.get());
    }
}
