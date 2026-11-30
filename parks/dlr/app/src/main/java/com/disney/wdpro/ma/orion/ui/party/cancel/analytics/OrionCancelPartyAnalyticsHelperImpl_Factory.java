package com.disney.wdpro.ma.orion.ui.party.cancel.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyAnalyticsProductStringFactory;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionCancelPartyAnalyticsHelperImpl_Factory implements e<OrionCancelPartyAnalyticsHelperImpl> {
    private final j<k> analyticsHelperProvider;
    private final j<MAAnalyticsSearchDataFactory> analyticsSearchDataFactoryProvider;
    private final j<String> callingClassProvider;
    private final j<OrionPartyAnalyticsProductStringFactory> productStringFactoryProvider;
    private final j<x> timeProvider;

    private OrionCancelPartyAnalyticsHelperImpl_Factory(j<k> jVar, j<String> jVar2, j<x> jVar3, j<MAAnalyticsSearchDataFactory> jVar4, j<OrionPartyAnalyticsProductStringFactory> jVar5) {
        this.analyticsHelperProvider = jVar;
        this.callingClassProvider = jVar2;
        this.timeProvider = jVar3;
        this.analyticsSearchDataFactoryProvider = jVar4;
        this.productStringFactoryProvider = jVar5;
    }

    public static OrionCancelPartyAnalyticsHelperImpl_Factory create(j<k> jVar, j<String> jVar2, j<x> jVar3, j<MAAnalyticsSearchDataFactory> jVar4, j<OrionPartyAnalyticsProductStringFactory> jVar5) {
        return new OrionCancelPartyAnalyticsHelperImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionCancelPartyAnalyticsHelperImpl newInstance(k kVar, String str, x xVar, MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, OrionPartyAnalyticsProductStringFactory orionPartyAnalyticsProductStringFactory) {
        return new OrionCancelPartyAnalyticsHelperImpl(kVar, str, xVar, mAAnalyticsSearchDataFactory, orionPartyAnalyticsProductStringFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCancelPartyAnalyticsHelperImpl m600get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (String) this.callingClassProvider.get(), (x) this.timeProvider.get(), (MAAnalyticsSearchDataFactory) this.analyticsSearchDataFactoryProvider.get(), (OrionPartyAnalyticsProductStringFactory) this.productStringFactoryProvider.get());
    }
}
