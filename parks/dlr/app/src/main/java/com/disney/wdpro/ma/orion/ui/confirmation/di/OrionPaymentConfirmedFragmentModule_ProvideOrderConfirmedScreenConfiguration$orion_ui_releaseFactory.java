package com.disney.wdpro.ma.orion.ui.confirmation.di;

import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.confirmation.config.OrionOrderConfirmationScreenConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentConfirmedFragmentModule_ProvideOrderConfirmedScreenConfiguration$orion_ui_releaseFactory implements e<OrionOrderConfirmationScreenConfig> {
    private final j<OrionFlowConfiguration> flowConfigurationProvider;
    private final OrionPaymentConfirmedFragmentModule module;

    private OrionPaymentConfirmedFragmentModule_ProvideOrderConfirmedScreenConfiguration$orion_ui_releaseFactory(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule, j<OrionFlowConfiguration> jVar) {
        this.module = orionPaymentConfirmedFragmentModule;
        this.flowConfigurationProvider = jVar;
    }

    public static OrionPaymentConfirmedFragmentModule_ProvideOrderConfirmedScreenConfiguration$orion_ui_releaseFactory create(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule, j<OrionFlowConfiguration> jVar) {
        return new OrionPaymentConfirmedFragmentModule_ProvideOrderConfirmedScreenConfiguration$orion_ui_releaseFactory(orionPaymentConfirmedFragmentModule, jVar);
    }

    public static OrionOrderConfirmationScreenConfig provideOrderConfirmedScreenConfiguration$orion_ui_release(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule, OrionFlowConfiguration orionFlowConfiguration) {
        return (OrionOrderConfirmationScreenConfig) i.e(orionPaymentConfirmedFragmentModule.provideOrderConfirmedScreenConfiguration$orion_ui_release(orionFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOrderConfirmationScreenConfig m82get() {
        return provideOrderConfirmedScreenConfiguration$orion_ui_release(this.module, (OrionFlowConfiguration) this.flowConfigurationProvider.get());
    }
}
