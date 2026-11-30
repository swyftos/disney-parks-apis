package com.disney.wdpro.ma.orion.ui.select_time.di;

import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.select_time.config.OrionSelectTimeScreenConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectATimeModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory implements e<OrionSelectTimeScreenConfig> {
    private final j<OrionFlowConfiguration> flowConfigurationProvider;
    private final OrionSelectATimeModule module;

    private OrionSelectATimeModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory(OrionSelectATimeModule orionSelectATimeModule, j<OrionFlowConfiguration> jVar) {
        this.module = orionSelectATimeModule;
        this.flowConfigurationProvider = jVar;
    }

    public static OrionSelectATimeModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory create(OrionSelectATimeModule orionSelectATimeModule, j<OrionFlowConfiguration> jVar) {
        return new OrionSelectATimeModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory(orionSelectATimeModule, jVar);
    }

    public static OrionSelectTimeScreenConfig provideOrionSelectTimeScreenConfiguration$orion_ui_release(OrionSelectATimeModule orionSelectATimeModule, OrionFlowConfiguration orionFlowConfiguration) {
        return (OrionSelectTimeScreenConfig) i.e(orionSelectATimeModule.provideOrionSelectTimeScreenConfiguration$orion_ui_release(orionFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectTimeScreenConfig m949get() {
        return provideOrionSelectTimeScreenConfiguration$orion_ui_release(this.module, (OrionFlowConfiguration) this.flowConfigurationProvider.get());
    }
}
