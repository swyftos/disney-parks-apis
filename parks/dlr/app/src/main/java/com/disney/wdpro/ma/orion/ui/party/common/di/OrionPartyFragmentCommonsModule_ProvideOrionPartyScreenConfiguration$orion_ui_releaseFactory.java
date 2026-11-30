package com.disney.wdpro.ma.orion.ui.party.common.di;

import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyFragmentCommonsModule_ProvideOrionPartyScreenConfiguration$orion_ui_releaseFactory implements e<OrionPartyScreenConfig> {
    private final j<OrionFlowConfiguration> flowConfigurationProvider;
    private final OrionPartyFragmentCommonsModule module;

    private OrionPartyFragmentCommonsModule_ProvideOrionPartyScreenConfiguration$orion_ui_releaseFactory(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<OrionFlowConfiguration> jVar) {
        this.module = orionPartyFragmentCommonsModule;
        this.flowConfigurationProvider = jVar;
    }

    public static OrionPartyFragmentCommonsModule_ProvideOrionPartyScreenConfiguration$orion_ui_releaseFactory create(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<OrionFlowConfiguration> jVar) {
        return new OrionPartyFragmentCommonsModule_ProvideOrionPartyScreenConfiguration$orion_ui_releaseFactory(orionPartyFragmentCommonsModule, jVar);
    }

    public static OrionPartyScreenConfig provideOrionPartyScreenConfiguration$orion_ui_release(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, OrionFlowConfiguration orionFlowConfiguration) {
        return (OrionPartyScreenConfig) i.e(orionPartyFragmentCommonsModule.provideOrionPartyScreenConfiguration$orion_ui_release(orionFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyScreenConfig m667get() {
        return provideOrionPartyScreenConfiguration$orion_ui_release(this.module, (OrionFlowConfiguration) this.flowConfigurationProvider.get());
    }
}
