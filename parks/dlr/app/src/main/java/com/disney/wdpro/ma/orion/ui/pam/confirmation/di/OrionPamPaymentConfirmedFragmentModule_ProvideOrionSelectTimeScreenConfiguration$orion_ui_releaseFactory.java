package com.disney.wdpro.ma.orion.ui.pam.confirmation.di;

import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.confirm.config.OrionSelectionConfirmedScreenConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentConfirmedFragmentModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory implements e<OrionSelectionConfirmedScreenConfig> {
    private final j<OrionFlowConfiguration> flowConfigurationProvider;
    private final OrionPamPaymentConfirmedFragmentModule module;

    private OrionPamPaymentConfirmedFragmentModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule, j<OrionFlowConfiguration> jVar) {
        this.module = orionPamPaymentConfirmedFragmentModule;
        this.flowConfigurationProvider = jVar;
    }

    public static OrionPamPaymentConfirmedFragmentModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory create(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule, j<OrionFlowConfiguration> jVar) {
        return new OrionPamPaymentConfirmedFragmentModule_ProvideOrionSelectTimeScreenConfiguration$orion_ui_releaseFactory(orionPamPaymentConfirmedFragmentModule, jVar);
    }

    public static OrionSelectionConfirmedScreenConfig provideOrionSelectTimeScreenConfiguration$orion_ui_release(OrionPamPaymentConfirmedFragmentModule orionPamPaymentConfirmedFragmentModule, OrionFlowConfiguration orionFlowConfiguration) {
        return (OrionSelectionConfirmedScreenConfig) i.e(orionPamPaymentConfirmedFragmentModule.provideOrionSelectTimeScreenConfiguration$orion_ui_release(orionFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectionConfirmedScreenConfig m543get() {
        return provideOrionSelectTimeScreenConfiguration$orion_ui_release(this.module, (OrionFlowConfiguration) this.flowConfigurationProvider.get());
    }
}
