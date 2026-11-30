package com.disney.wdpro.ma.orion.ui.review.flex.booking.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexReviewBookingModule_ProvideDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionFlexReviewBookingModule module;

    private OrionFlexReviewBookingModule_ProvideDimensionTransformer$orion_ui_releaseFactory(OrionFlexReviewBookingModule orionFlexReviewBookingModule) {
        this.module = orionFlexReviewBookingModule;
    }

    public static OrionFlexReviewBookingModule_ProvideDimensionTransformer$orion_ui_releaseFactory create(OrionFlexReviewBookingModule orionFlexReviewBookingModule) {
        return new OrionFlexReviewBookingModule_ProvideDimensionTransformer$orion_ui_releaseFactory(orionFlexReviewBookingModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$orion_ui_release(OrionFlexReviewBookingModule orionFlexReviewBookingModule) {
        return (MADimensionSpecTransformer) i.e(orionFlexReviewBookingModule.provideDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m836get() {
        return provideDimensionTransformer$orion_ui_release(this.module);
    }
}
