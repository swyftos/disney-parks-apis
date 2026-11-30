package com.disney.wdpro.ma.orion.ui.confirm.di;

import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.confirm.config.OrionSelectionConfirmedScreenConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionConfirmedModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory implements e<OrionSelectionConfirmedScreenConfig> {
    private final j<OrionFlowConfiguration> flowConfigurationProvider;
    private final OrionSelectionConfirmedModule module;

    private OrionSelectionConfirmedModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory(OrionSelectionConfirmedModule orionSelectionConfirmedModule, j<OrionFlowConfiguration> jVar) {
        this.module = orionSelectionConfirmedModule;
        this.flowConfigurationProvider = jVar;
    }

    public static OrionSelectionConfirmedModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory create(OrionSelectionConfirmedModule orionSelectionConfirmedModule, j<OrionFlowConfiguration> jVar) {
        return new OrionSelectionConfirmedModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory(orionSelectionConfirmedModule, jVar);
    }

    public static OrionSelectionConfirmedScreenConfig provideOrionSelectTimeScreenConfiguration$orion_ui_release(OrionSelectionConfirmedModule orionSelectionConfirmedModule, OrionFlowConfiguration orionFlowConfiguration) {
        return (OrionSelectionConfirmedScreenConfig) i.e(orionSelectionConfirmedModule.provideOrionSelectTimeScreenConfiguration$orion_ui_release(orionFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectionConfirmedScreenConfig m65get() {
        return provideOrionSelectTimeScreenConfiguration$orion_ui_release(this.module, (OrionFlowConfiguration) this.flowConfigurationProvider.get());
    }
}
