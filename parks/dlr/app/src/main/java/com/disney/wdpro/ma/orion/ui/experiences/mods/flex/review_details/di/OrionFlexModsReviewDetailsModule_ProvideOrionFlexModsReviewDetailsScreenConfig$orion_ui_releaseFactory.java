package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di;

import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsScreenConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewDetailsModule_ProvideOrionFlexModsReviewDetailsScreenConfig$orion_ui_releaseFactory implements e<OrionFlexModsReviewDetailsScreenConfig> {
    private final j<OrionFlowConfiguration> flowConfigurationProvider;
    private final OrionFlexModsReviewDetailsModule module;

    private OrionFlexModsReviewDetailsModule_ProvideOrionFlexModsReviewDetailsScreenConfig$orion_ui_releaseFactory(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule, j<OrionFlowConfiguration> jVar) {
        this.module = orionFlexModsReviewDetailsModule;
        this.flowConfigurationProvider = jVar;
    }

    public static OrionFlexModsReviewDetailsModule_ProvideOrionFlexModsReviewDetailsScreenConfig$orion_ui_releaseFactory create(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule, j<OrionFlowConfiguration> jVar) {
        return new OrionFlexModsReviewDetailsModule_ProvideOrionFlexModsReviewDetailsScreenConfig$orion_ui_releaseFactory(orionFlexModsReviewDetailsModule, jVar);
    }

    public static OrionFlexModsReviewDetailsScreenConfig provideOrionFlexModsReviewDetailsScreenConfig$orion_ui_release(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule, OrionFlowConfiguration orionFlowConfiguration) {
        return (OrionFlexModsReviewDetailsScreenConfig) i.e(orionFlexModsReviewDetailsModule.provideOrionFlexModsReviewDetailsScreenConfig$orion_ui_release(orionFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsReviewDetailsScreenConfig m387get() {
        return provideOrionFlexModsReviewDetailsScreenConfig$orion_ui_release(this.module, (OrionFlowConfiguration) this.flowConfigurationProvider.get());
    }
}
