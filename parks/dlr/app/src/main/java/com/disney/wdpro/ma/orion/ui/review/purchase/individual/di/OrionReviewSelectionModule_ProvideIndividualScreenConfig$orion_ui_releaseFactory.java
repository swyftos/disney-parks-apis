package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import com.disney.wdpro.ma.orion.ui.common.config.DefaultOrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.review.purchase.OrionPurchaseReviewScreenConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionModule_ProvideIndividualScreenConfig$orion_ui_releaseFactory implements e<OrionPurchaseReviewScreenConfig> {
    private final j<DefaultOrionFlowConfiguration> defaultFlowConfigurationProvider;
    private final OrionReviewSelectionModule module;

    private OrionReviewSelectionModule_ProvideIndividualScreenConfig$orion_ui_releaseFactory(OrionReviewSelectionModule orionReviewSelectionModule, j<DefaultOrionFlowConfiguration> jVar) {
        this.module = orionReviewSelectionModule;
        this.defaultFlowConfigurationProvider = jVar;
    }

    public static OrionReviewSelectionModule_ProvideIndividualScreenConfig$orion_ui_releaseFactory create(OrionReviewSelectionModule orionReviewSelectionModule, j<DefaultOrionFlowConfiguration> jVar) {
        return new OrionReviewSelectionModule_ProvideIndividualScreenConfig$orion_ui_releaseFactory(orionReviewSelectionModule, jVar);
    }

    public static OrionPurchaseReviewScreenConfig provideIndividualScreenConfig$orion_ui_release(OrionReviewSelectionModule orionReviewSelectionModule, DefaultOrionFlowConfiguration defaultOrionFlowConfiguration) {
        return (OrionPurchaseReviewScreenConfig) i.e(orionReviewSelectionModule.provideIndividualScreenConfig$orion_ui_release(defaultOrionFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPurchaseReviewScreenConfig m907get() {
        return provideIndividualScreenConfig$orion_ui_release(this.module, (DefaultOrionFlowConfiguration) this.defaultFlowConfigurationProvider.get());
    }
}
