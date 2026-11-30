package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import com.disney.wdpro.ma.das.ui.cancel.party_cancel.config.DasCancelPartyScreenConfig;
import com.disney.wdpro.ma.das.ui.common.config.DefaultDasFlowConfiguration;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelPartyModule_ProvideCancelPartyScreenConfig$ma_das_ui_releaseFactory implements e<DasCancelPartyScreenConfig> {
    private final j<DefaultDasFlowConfiguration> dasFlowConfigurationProvider;
    private final DasCancelPartyModule module;

    private DasCancelPartyModule_ProvideCancelPartyScreenConfig$ma_das_ui_releaseFactory(DasCancelPartyModule dasCancelPartyModule, j<DefaultDasFlowConfiguration> jVar) {
        this.module = dasCancelPartyModule;
        this.dasFlowConfigurationProvider = jVar;
    }

    public static DasCancelPartyModule_ProvideCancelPartyScreenConfig$ma_das_ui_releaseFactory create(DasCancelPartyModule dasCancelPartyModule, j<DefaultDasFlowConfiguration> jVar) {
        return new DasCancelPartyModule_ProvideCancelPartyScreenConfig$ma_das_ui_releaseFactory(dasCancelPartyModule, jVar);
    }

    public static DasCancelPartyScreenConfig provideCancelPartyScreenConfig$ma_das_ui_release(DasCancelPartyModule dasCancelPartyModule, DefaultDasFlowConfiguration defaultDasFlowConfiguration) {
        return (DasCancelPartyScreenConfig) i.e(dasCancelPartyModule.provideCancelPartyScreenConfig$ma_das_ui_release(defaultDasFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasCancelPartyScreenConfig m141get() {
        return provideCancelPartyScreenConfig$ma_das_ui_release(this.module, (DefaultDasFlowConfiguration) this.dasFlowConfigurationProvider.get());
    }
}
