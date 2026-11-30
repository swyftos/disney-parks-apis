package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.common.config.DefaultOrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionUiModule_ProvideOrionFlowConfiguration$orion_ui_releaseFactory implements tk0.e<OrionFlowConfiguration> {
    private final OrionUiModule module;
    private final tk0.j<DefaultOrionFlowConfiguration> orionFlowConfigurationProvider;

    private OrionUiModule_ProvideOrionFlowConfiguration$orion_ui_releaseFactory(OrionUiModule orionUiModule, tk0.j<DefaultOrionFlowConfiguration> jVar) {
        this.module = orionUiModule;
        this.orionFlowConfigurationProvider = jVar;
    }

    public static OrionUiModule_ProvideOrionFlowConfiguration$orion_ui_releaseFactory create(OrionUiModule orionUiModule, tk0.j<DefaultOrionFlowConfiguration> jVar) {
        return new OrionUiModule_ProvideOrionFlowConfiguration$orion_ui_releaseFactory(orionUiModule, jVar);
    }

    public static OrionFlowConfiguration provideOrionFlowConfiguration$orion_ui_release(OrionUiModule orionUiModule, DefaultOrionFlowConfiguration defaultOrionFlowConfiguration) {
        return (OrionFlowConfiguration) tk0.i.e(orionUiModule.provideOrionFlowConfiguration$orion_ui_release(defaultOrionFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlowConfiguration m212get() {
        return provideOrionFlowConfiguration$orion_ui_release(this.module, (DefaultOrionFlowConfiguration) this.orionFlowConfigurationProvider.get());
    }
}
