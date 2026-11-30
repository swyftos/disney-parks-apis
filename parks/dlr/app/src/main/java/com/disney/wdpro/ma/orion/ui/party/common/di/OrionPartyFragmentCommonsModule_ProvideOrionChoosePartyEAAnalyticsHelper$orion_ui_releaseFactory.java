package com.disney.wdpro.ma.orion.ui.party.common.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyGeneralAnalyticsHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyFragmentCommonsModule_ProvideOrionChoosePartyEAAnalyticsHelper$orion_ui_releaseFactory implements e<OrionChoosePartyGeneralAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final OrionPartyFragmentCommonsModule module;

    private OrionPartyFragmentCommonsModule_ProvideOrionChoosePartyEAAnalyticsHelper$orion_ui_releaseFactory(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<k> jVar) {
        this.module = orionPartyFragmentCommonsModule;
        this.analyticsHelperProvider = jVar;
    }

    public static OrionPartyFragmentCommonsModule_ProvideOrionChoosePartyEAAnalyticsHelper$orion_ui_releaseFactory create(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<k> jVar) {
        return new OrionPartyFragmentCommonsModule_ProvideOrionChoosePartyEAAnalyticsHelper$orion_ui_releaseFactory(orionPartyFragmentCommonsModule, jVar);
    }

    public static OrionChoosePartyGeneralAnalyticsHelper provideOrionChoosePartyEAAnalyticsHelper$orion_ui_release(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, k kVar) {
        return (OrionChoosePartyGeneralAnalyticsHelper) i.e(orionPartyFragmentCommonsModule.provideOrionChoosePartyEAAnalyticsHelper$orion_ui_release(kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionChoosePartyGeneralAnalyticsHelper m658get() {
        return provideOrionChoosePartyEAAnalyticsHelper$orion_ui_release(this.module, (k) this.analyticsHelperProvider.get());
    }
}
