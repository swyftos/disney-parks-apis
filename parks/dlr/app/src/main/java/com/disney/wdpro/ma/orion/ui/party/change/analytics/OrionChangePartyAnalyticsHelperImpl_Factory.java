package com.disney.wdpro.ma.orion.ui.party.change.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyAnalyticsHelperImpl_Factory implements e<OrionChangePartyAnalyticsHelperImpl> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final j<OrionChangePartyContextMapFactory> contextMapFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionDataForChangePartyAnalyticsFactory> dataForAnalyticsFactoryProvider;

    private OrionChangePartyAnalyticsHelperImpl_Factory(j<k> jVar, j<String> jVar2, j<OrionChangePartyContextMapFactory> jVar3, j<OrionDataForChangePartyAnalyticsFactory> jVar4, j<o> jVar5) {
        this.analyticsHelperProvider = jVar;
        this.callingClassProvider = jVar2;
        this.contextMapFactoryProvider = jVar3;
        this.dataForAnalyticsFactoryProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static OrionChangePartyAnalyticsHelperImpl_Factory create(j<k> jVar, j<String> jVar2, j<OrionChangePartyContextMapFactory> jVar3, j<OrionDataForChangePartyAnalyticsFactory> jVar4, j<o> jVar5) {
        return new OrionChangePartyAnalyticsHelperImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionChangePartyAnalyticsHelperImpl newInstance(k kVar, String str, OrionChangePartyContextMapFactory orionChangePartyContextMapFactory, OrionDataForChangePartyAnalyticsFactory orionDataForChangePartyAnalyticsFactory, o oVar) {
        return new OrionChangePartyAnalyticsHelperImpl(kVar, str, orionChangePartyContextMapFactory, orionDataForChangePartyAnalyticsFactory, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionChangePartyAnalyticsHelperImpl m617get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (String) this.callingClassProvider.get(), (OrionChangePartyContextMapFactory) this.contextMapFactoryProvider.get(), (OrionDataForChangePartyAnalyticsFactory) this.dataForAnalyticsFactoryProvider.get(), (o) this.crashHelperProvider.get());
    }
}
