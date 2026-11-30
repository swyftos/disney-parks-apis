package com.disney.wdpro.ma.orion.ui.party.common.di;

import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyAnalyticsProductStringFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.OrionPartyAnalyticsManager;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyAlertsAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyEligibilityAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyGeneralAnalyticsHelper;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyFragmentCommonsModule_ProvideOrionChoosePartyAnalyticsManager$orion_ui_releaseFactory implements e<OrionPartyAnalyticsManager> {
    private final j<OrionChoosePartyEligibilityAnalyticsHelper> accessibilityEligibilityAnalyticsHelperProvider;
    private final j<OrionChoosePartyAlertsAnalyticsHelper> alertsAnalyticsHelperProvider;
    private final j<MAAnalyticsSearchDataFactory> analyticsSearchDataFactoryProvider;
    private final j<String> callingClassProvider;
    private final j<OrionChoosePartyGeneralAnalyticsHelper> eaAnalyticsHelperProvider;
    private final OrionPartyFragmentCommonsModule module;
    private final j<OrionPartyAnalyticsProductStringFactory> productStringFactoryProvider;

    private OrionPartyFragmentCommonsModule_ProvideOrionChoosePartyAnalyticsManager$orion_ui_releaseFactory(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<String> jVar, j<OrionChoosePartyAlertsAnalyticsHelper> jVar2, j<OrionChoosePartyGeneralAnalyticsHelper> jVar3, j<OrionChoosePartyEligibilityAnalyticsHelper> jVar4, j<MAAnalyticsSearchDataFactory> jVar5, j<OrionPartyAnalyticsProductStringFactory> jVar6) {
        this.module = orionPartyFragmentCommonsModule;
        this.callingClassProvider = jVar;
        this.alertsAnalyticsHelperProvider = jVar2;
        this.eaAnalyticsHelperProvider = jVar3;
        this.accessibilityEligibilityAnalyticsHelperProvider = jVar4;
        this.analyticsSearchDataFactoryProvider = jVar5;
        this.productStringFactoryProvider = jVar6;
    }

    public static OrionPartyFragmentCommonsModule_ProvideOrionChoosePartyAnalyticsManager$orion_ui_releaseFactory create(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<String> jVar, j<OrionChoosePartyAlertsAnalyticsHelper> jVar2, j<OrionChoosePartyGeneralAnalyticsHelper> jVar3, j<OrionChoosePartyEligibilityAnalyticsHelper> jVar4, j<MAAnalyticsSearchDataFactory> jVar5, j<OrionPartyAnalyticsProductStringFactory> jVar6) {
        return new OrionPartyFragmentCommonsModule_ProvideOrionChoosePartyAnalyticsManager$orion_ui_releaseFactory(orionPartyFragmentCommonsModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrionPartyAnalyticsManager provideOrionChoosePartyAnalyticsManager$orion_ui_release(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, String str, OrionChoosePartyAlertsAnalyticsHelper orionChoosePartyAlertsAnalyticsHelper, OrionChoosePartyGeneralAnalyticsHelper orionChoosePartyGeneralAnalyticsHelper, OrionChoosePartyEligibilityAnalyticsHelper orionChoosePartyEligibilityAnalyticsHelper, MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, OrionPartyAnalyticsProductStringFactory orionPartyAnalyticsProductStringFactory) {
        return (OrionPartyAnalyticsManager) i.e(orionPartyFragmentCommonsModule.provideOrionChoosePartyAnalyticsManager$orion_ui_release(str, orionChoosePartyAlertsAnalyticsHelper, orionChoosePartyGeneralAnalyticsHelper, orionChoosePartyEligibilityAnalyticsHelper, mAAnalyticsSearchDataFactory, orionPartyAnalyticsProductStringFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyAnalyticsManager m657get() {
        return provideOrionChoosePartyAnalyticsManager$orion_ui_release(this.module, (String) this.callingClassProvider.get(), (OrionChoosePartyAlertsAnalyticsHelper) this.alertsAnalyticsHelperProvider.get(), (OrionChoosePartyGeneralAnalyticsHelper) this.eaAnalyticsHelperProvider.get(), (OrionChoosePartyEligibilityAnalyticsHelper) this.accessibilityEligibilityAnalyticsHelperProvider.get(), (MAAnalyticsSearchDataFactory) this.analyticsSearchDataFactoryProvider.get(), (OrionPartyAnalyticsProductStringFactory) this.productStringFactoryProvider.get());
    }
}
