package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.common.config.DasFlowConfiguration;
import com.disney.wdpro.ma.das.ui.common.config.DefaultDasFlowConfiguration;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasUiModule_ProvideDasFlowConfiguration$ma_das_ui_releaseFactory implements e<DasFlowConfiguration> {
    private final j<DefaultDasFlowConfiguration> dasFlowConfigurationProvider;
    private final DasUiModule module;

    private DasUiModule_ProvideDasFlowConfiguration$ma_das_ui_releaseFactory(DasUiModule dasUiModule, j<DefaultDasFlowConfiguration> jVar) {
        this.module = dasUiModule;
        this.dasFlowConfigurationProvider = jVar;
    }

    public static DasUiModule_ProvideDasFlowConfiguration$ma_das_ui_releaseFactory create(DasUiModule dasUiModule, j<DefaultDasFlowConfiguration> jVar) {
        return new DasUiModule_ProvideDasFlowConfiguration$ma_das_ui_releaseFactory(dasUiModule, jVar);
    }

    public static DasFlowConfiguration provideDasFlowConfiguration$ma_das_ui_release(DasUiModule dasUiModule, DefaultDasFlowConfiguration defaultDasFlowConfiguration) {
        return (DasFlowConfiguration) i.e(dasUiModule.provideDasFlowConfiguration$ma_das_ui_release(defaultDasFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasFlowConfiguration m218get() {
        return provideDasFlowConfiguration$ma_das_ui_release(this.module, (DefaultDasFlowConfiguration) this.dasFlowConfigurationProvider.get());
    }
}
