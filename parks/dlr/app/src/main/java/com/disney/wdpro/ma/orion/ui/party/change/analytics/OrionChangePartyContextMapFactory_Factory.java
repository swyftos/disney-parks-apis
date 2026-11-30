package com.disney.wdpro.ma.orion.ui.party.change.analytics;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyAnalyticsProductStringFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyAlertsAnalyticsHelper;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyContextMapFactory_Factory implements e<OrionChangePartyContextMapFactory> {
    private final j<OrionChoosePartyAlertsAnalyticsHelper> alertsAnalyticsHelperProvider;
    private final j<MAAnalyticsSearchDataFactory> analyticsSearchDataFactoryProvider;
    private final j<String> callingClassProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionPartyAnalyticsProductStringFactory> productStringFactoryProvider;

    private OrionChangePartyContextMapFactory_Factory(j<String> jVar, j<MAAnalyticsSearchDataFactory> jVar2, j<OrionPartyAnalyticsProductStringFactory> jVar3, j<OrionChoosePartyAlertsAnalyticsHelper> jVar4, j<o> jVar5) {
        this.callingClassProvider = jVar;
        this.analyticsSearchDataFactoryProvider = jVar2;
        this.productStringFactoryProvider = jVar3;
        this.alertsAnalyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static OrionChangePartyContextMapFactory_Factory create(j<String> jVar, j<MAAnalyticsSearchDataFactory> jVar2, j<OrionPartyAnalyticsProductStringFactory> jVar3, j<OrionChoosePartyAlertsAnalyticsHelper> jVar4, j<o> jVar5) {
        return new OrionChangePartyContextMapFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionChangePartyContextMapFactory newInstance(String str, MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, OrionPartyAnalyticsProductStringFactory orionPartyAnalyticsProductStringFactory, OrionChoosePartyAlertsAnalyticsHelper orionChoosePartyAlertsAnalyticsHelper, o oVar) {
        return new OrionChangePartyContextMapFactory(str, mAAnalyticsSearchDataFactory, orionPartyAnalyticsProductStringFactory, orionChoosePartyAlertsAnalyticsHelper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionChangePartyContextMapFactory m618get() {
        return newInstance((String) this.callingClassProvider.get(), (MAAnalyticsSearchDataFactory) this.analyticsSearchDataFactoryProvider.get(), (OrionPartyAnalyticsProductStringFactory) this.productStringFactoryProvider.get(), (OrionChoosePartyAlertsAnalyticsHelper) this.alertsAnalyticsHelperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
