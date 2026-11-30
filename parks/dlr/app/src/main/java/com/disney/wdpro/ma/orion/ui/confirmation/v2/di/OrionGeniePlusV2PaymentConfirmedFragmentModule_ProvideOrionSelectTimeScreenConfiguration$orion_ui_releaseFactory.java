package com.disney.wdpro.ma.orion.ui.confirmation.v2.di;

import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.confirm.config.OrionSelectionConfirmedScreenConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory implements e<OrionSelectionConfirmedScreenConfig> {
    private final j<OrionFlowConfiguration> flowConfigurationProvider;
    private final OrionGeniePlusV2PaymentConfirmedFragmentModule module;

    private OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule, j<OrionFlowConfiguration> jVar) {
        this.module = orionGeniePlusV2PaymentConfirmedFragmentModule;
        this.flowConfigurationProvider = jVar;
    }

    public static OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory create(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule, j<OrionFlowConfiguration> jVar) {
        return new OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory(orionGeniePlusV2PaymentConfirmedFragmentModule, jVar);
    }

    public static OrionSelectionConfirmedScreenConfig provideOrionSelectTimeScreenConfiguration$orion_ui_release(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule, OrionFlowConfiguration orionFlowConfiguration) {
        return (OrionSelectionConfirmedScreenConfig) i.e(orionGeniePlusV2PaymentConfirmedFragmentModule.provideOrionSelectTimeScreenConfiguration$orion_ui_release(orionFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectionConfirmedScreenConfig m100get() {
        return provideOrionSelectTimeScreenConfiguration$orion_ui_release(this.module, (OrionFlowConfiguration) this.flowConfigurationProvider.get());
    }
}
