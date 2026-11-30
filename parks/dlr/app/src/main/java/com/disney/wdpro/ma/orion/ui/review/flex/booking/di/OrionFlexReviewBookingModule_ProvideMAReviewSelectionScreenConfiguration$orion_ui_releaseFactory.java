package com.disney.wdpro.ma.orion.ui.review.flex.booking.di;

import com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration;
import com.disney.wdpro.ma.support.review_selection.config.MAReviewSelectionScreenConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexReviewBookingModule_ProvideMAReviewSelectionScreenConfiguration$orion_ui_releaseFactory implements e<MAReviewSelectionScreenConfig> {
    private final j<OrionFlowConfiguration> flowConfigurationProvider;
    private final OrionFlexReviewBookingModule module;

    private OrionFlexReviewBookingModule_ProvideMAReviewSelectionScreenConfiguration$orion_ui_releaseFactory(OrionFlexReviewBookingModule orionFlexReviewBookingModule, j<OrionFlowConfiguration> jVar) {
        this.module = orionFlexReviewBookingModule;
        this.flowConfigurationProvider = jVar;
    }

    public static OrionFlexReviewBookingModule_ProvideMAReviewSelectionScreenConfiguration$orion_ui_releaseFactory create(OrionFlexReviewBookingModule orionFlexReviewBookingModule, j<OrionFlowConfiguration> jVar) {
        return new OrionFlexReviewBookingModule_ProvideMAReviewSelectionScreenConfiguration$orion_ui_releaseFactory(orionFlexReviewBookingModule, jVar);
    }

    public static MAReviewSelectionScreenConfig provideMAReviewSelectionScreenConfiguration$orion_ui_release(OrionFlexReviewBookingModule orionFlexReviewBookingModule, OrionFlowConfiguration orionFlowConfiguration) {
        return (MAReviewSelectionScreenConfig) i.e(orionFlexReviewBookingModule.provideMAReviewSelectionScreenConfiguration$orion_ui_release(orionFlowConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAReviewSelectionScreenConfig m839get() {
        return provideMAReviewSelectionScreenConfiguration$orion_ui_release(this.module, (OrionFlowConfiguration) this.flowConfigurationProvider.get());
    }
}
