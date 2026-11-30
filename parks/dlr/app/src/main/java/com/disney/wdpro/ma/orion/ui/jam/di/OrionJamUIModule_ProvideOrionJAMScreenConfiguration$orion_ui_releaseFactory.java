package com.disney.wdpro.ma.orion.ui.jam.di;

import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamScreenConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionJamUIModule_ProvideOrionJAMScreenConfiguration$orion_ui_releaseFactory implements e<OrionJamScreenConfig> {
    private final j<OrionFlowConfiguration> flowConfigurationProvider;
    private final OrionJamUIModule module;

    private OrionJamUIModule_ProvideOrionJAMScreenConfiguration$orion_ui_releaseFactory(OrionJamUIModule orionJamUIModule, j<OrionFlowConfiguration> jVar) {
        this.module = orionJamUIModule;
        this.flowConfigurationProvider = jVar;
    }

    public static OrionJamUIModule_ProvideOrionJAMScreenConfiguration$orion_ui_releaseFactory create(OrionJamUIModule orionJamUIModule, j<OrionFlowConfiguration> jVar) {
        return new OrionJamUIModule_ProvideOrionJAMScreenConfiguration$orion_ui_releaseFactory(orionJamUIModule, jVar);
    }

    public static OrionJamScreenConfig provideOrionJAMScreenConfiguration$orion_ui_release(OrionJamUIModule orionJamUIModule, OrionFlowConfiguration orionFlowConfiguration) {
        return (OrionJamScreenConfig) i.e(orionJamUIModule.provideOrionJAMScreenConfiguration$orion_ui_release(orionFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionJamScreenConfig m457get() {
        return provideOrionJAMScreenConfiguration$orion_ui_release(this.module, (OrionFlowConfiguration) this.flowConfigurationProvider.get());
    }
}
