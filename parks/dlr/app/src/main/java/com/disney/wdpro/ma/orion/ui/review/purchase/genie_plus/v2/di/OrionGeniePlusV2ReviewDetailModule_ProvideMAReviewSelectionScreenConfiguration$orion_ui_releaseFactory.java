package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.review.purchase.OrionPurchaseReviewScreenConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2ReviewDetailModule_ProvideMAReviewSelectionScreenConfiguration$orion_ui_releaseFactory implements e<OrionPurchaseReviewScreenConfig> {
    private final j<OrionFlowConfiguration> flowConfigurationProvider;
    private final OrionGeniePlusV2ReviewDetailModule module;

    private OrionGeniePlusV2ReviewDetailModule_ProvideMAReviewSelectionScreenConfiguration$orion_ui_releaseFactory(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<OrionFlowConfiguration> jVar) {
        this.module = orionGeniePlusV2ReviewDetailModule;
        this.flowConfigurationProvider = jVar;
    }

    public static OrionGeniePlusV2ReviewDetailModule_ProvideMAReviewSelectionScreenConfiguration$orion_ui_releaseFactory create(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<OrionFlowConfiguration> jVar) {
        return new OrionGeniePlusV2ReviewDetailModule_ProvideMAReviewSelectionScreenConfiguration$orion_ui_releaseFactory(orionGeniePlusV2ReviewDetailModule, jVar);
    }

    public static OrionPurchaseReviewScreenConfig provideMAReviewSelectionScreenConfiguration$orion_ui_release(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, OrionFlowConfiguration orionFlowConfiguration) {
        return (OrionPurchaseReviewScreenConfig) i.e(orionGeniePlusV2ReviewDetailModule.provideMAReviewSelectionScreenConfiguration$orion_ui_release(orionFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPurchaseReviewScreenConfig m865get() {
        return provideMAReviewSelectionScreenConfiguration$orion_ui_release(this.module, (OrionFlowConfiguration) this.flowConfigurationProvider.get());
    }
}
