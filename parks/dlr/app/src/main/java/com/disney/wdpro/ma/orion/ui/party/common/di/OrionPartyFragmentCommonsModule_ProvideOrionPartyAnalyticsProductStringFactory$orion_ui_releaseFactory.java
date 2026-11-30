package com.disney.wdpro.ma.orion.ui.party.common.di;

import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyAnalyticsProductStringFactory;
import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyEVarBuilder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyFragmentCommonsModule_ProvideOrionPartyAnalyticsProductStringFactory$orion_ui_releaseFactory implements e<OrionPartyAnalyticsProductStringFactory> {
    private final j<OrionPartyEVarBuilder> eVarBuilderProvider;
    private final OrionPartyFragmentCommonsModule module;

    private OrionPartyFragmentCommonsModule_ProvideOrionPartyAnalyticsProductStringFactory$orion_ui_releaseFactory(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<OrionPartyEVarBuilder> jVar) {
        this.module = orionPartyFragmentCommonsModule;
        this.eVarBuilderProvider = jVar;
    }

    public static OrionPartyFragmentCommonsModule_ProvideOrionPartyAnalyticsProductStringFactory$orion_ui_releaseFactory create(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<OrionPartyEVarBuilder> jVar) {
        return new OrionPartyFragmentCommonsModule_ProvideOrionPartyAnalyticsProductStringFactory$orion_ui_releaseFactory(orionPartyFragmentCommonsModule, jVar);
    }

    public static OrionPartyAnalyticsProductStringFactory provideOrionPartyAnalyticsProductStringFactory$orion_ui_release(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, OrionPartyEVarBuilder orionPartyEVarBuilder) {
        return (OrionPartyAnalyticsProductStringFactory) i.e(orionPartyFragmentCommonsModule.provideOrionPartyAnalyticsProductStringFactory$orion_ui_release(orionPartyEVarBuilder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyAnalyticsProductStringFactory m662get() {
        return provideOrionPartyAnalyticsProductStringFactory$orion_ui_release(this.module, (OrionPartyEVarBuilder) this.eVarBuilderProvider.get());
    }
}
