package com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics;

import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyAnalyticsProductStringFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyAlertsAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyEligibilityAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyGeneralAnalyticsHelper;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartySelectionAnalyticsManagerImpl_Factory implements e<OrionPartySelectionAnalyticsManagerImpl> {
    private final j<OrionChoosePartyAlertsAnalyticsHelper> alertsAnalyticsHelperProvider;
    private final j<MAAnalyticsSearchDataFactory> analyticsSearchDataFactoryProvider;
    private final j<String> callingClassNameProvider;
    private final j<OrionChoosePartyEligibilityAnalyticsHelper> eligibilityAnalyticsHelperProvider;
    private final j<OrionChoosePartyGeneralAnalyticsHelper> generalAnalyticsHelperProvider;
    private final j<OrionPartyAnalyticsProductStringFactory> productStringFactoryProvider;

    private OrionPartySelectionAnalyticsManagerImpl_Factory(j<String> jVar, j<OrionChoosePartyAlertsAnalyticsHelper> jVar2, j<OrionChoosePartyGeneralAnalyticsHelper> jVar3, j<OrionChoosePartyEligibilityAnalyticsHelper> jVar4, j<MAAnalyticsSearchDataFactory> jVar5, j<OrionPartyAnalyticsProductStringFactory> jVar6) {
        this.callingClassNameProvider = jVar;
        this.alertsAnalyticsHelperProvider = jVar2;
        this.generalAnalyticsHelperProvider = jVar3;
        this.eligibilityAnalyticsHelperProvider = jVar4;
        this.analyticsSearchDataFactoryProvider = jVar5;
        this.productStringFactoryProvider = jVar6;
    }

    public static OrionPartySelectionAnalyticsManagerImpl_Factory create(j<String> jVar, j<OrionChoosePartyAlertsAnalyticsHelper> jVar2, j<OrionChoosePartyGeneralAnalyticsHelper> jVar3, j<OrionChoosePartyEligibilityAnalyticsHelper> jVar4, j<MAAnalyticsSearchDataFactory> jVar5, j<OrionPartyAnalyticsProductStringFactory> jVar6) {
        return new OrionPartySelectionAnalyticsManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrionPartySelectionAnalyticsManagerImpl newInstance(String str, OrionChoosePartyAlertsAnalyticsHelper orionChoosePartyAlertsAnalyticsHelper, OrionChoosePartyGeneralAnalyticsHelper orionChoosePartyGeneralAnalyticsHelper, OrionChoosePartyEligibilityAnalyticsHelper orionChoosePartyEligibilityAnalyticsHelper, MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, OrionPartyAnalyticsProductStringFactory orionPartyAnalyticsProductStringFactory) {
        return new OrionPartySelectionAnalyticsManagerImpl(str, orionChoosePartyAlertsAnalyticsHelper, orionChoosePartyGeneralAnalyticsHelper, orionChoosePartyEligibilityAnalyticsHelper, mAAnalyticsSearchDataFactory, orionPartyAnalyticsProductStringFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartySelectionAnalyticsManagerImpl m672get() {
        return newInstance((String) this.callingClassNameProvider.get(), (OrionChoosePartyAlertsAnalyticsHelper) this.alertsAnalyticsHelperProvider.get(), (OrionChoosePartyGeneralAnalyticsHelper) this.generalAnalyticsHelperProvider.get(), (OrionChoosePartyEligibilityAnalyticsHelper) this.eligibilityAnalyticsHelperProvider.get(), (MAAnalyticsSearchDataFactory) this.analyticsSearchDataFactoryProvider.get(), (OrionPartyAnalyticsProductStringFactory) this.productStringFactoryProvider.get());
    }
}
