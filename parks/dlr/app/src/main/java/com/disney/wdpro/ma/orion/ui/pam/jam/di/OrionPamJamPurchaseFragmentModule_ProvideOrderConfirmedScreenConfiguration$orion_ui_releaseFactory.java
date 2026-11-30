package com.disney.wdpro.ma.orion.ui.pam.jam.di;

import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.config.PlanningOrderConfirmationScreenConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamJamPurchaseFragmentModule_ProvideOrderConfirmedScreenConfiguration$orion_ui_releaseFactory implements e<PlanningOrderConfirmationScreenConfig> {
    private final j<OrionFlowConfiguration> flowConfigurationProvider;
    private final OrionPamJamPurchaseFragmentModule module;

    private OrionPamJamPurchaseFragmentModule_ProvideOrderConfirmedScreenConfiguration$orion_ui_releaseFactory(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule, j<OrionFlowConfiguration> jVar) {
        this.module = orionPamJamPurchaseFragmentModule;
        this.flowConfigurationProvider = jVar;
    }

    public static OrionPamJamPurchaseFragmentModule_ProvideOrderConfirmedScreenConfiguration$orion_ui_releaseFactory create(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule, j<OrionFlowConfiguration> jVar) {
        return new OrionPamJamPurchaseFragmentModule_ProvideOrderConfirmedScreenConfiguration$orion_ui_releaseFactory(orionPamJamPurchaseFragmentModule, jVar);
    }

    public static PlanningOrderConfirmationScreenConfig provideOrderConfirmedScreenConfiguration$orion_ui_release(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule, OrionFlowConfiguration orionFlowConfiguration) {
        return (PlanningOrderConfirmationScreenConfig) i.e(orionPamJamPurchaseFragmentModule.provideOrderConfirmedScreenConfiguration$orion_ui_release(orionFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PlanningOrderConfirmationScreenConfig m560get() {
        return provideOrderConfirmedScreenConfiguration$orion_ui_release(this.module, (OrionFlowConfiguration) this.flowConfigurationProvider.get());
    }
}
