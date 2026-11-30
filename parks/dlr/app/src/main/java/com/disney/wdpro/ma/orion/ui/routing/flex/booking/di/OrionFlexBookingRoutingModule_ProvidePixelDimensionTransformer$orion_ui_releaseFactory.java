package com.disney.wdpro.ma.orion.ui.routing.flex.booking.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexBookingRoutingModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionFlexBookingRoutingModule module;

    private OrionFlexBookingRoutingModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory(OrionFlexBookingRoutingModule orionFlexBookingRoutingModule) {
        this.module = orionFlexBookingRoutingModule;
    }

    public static OrionFlexBookingRoutingModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory create(OrionFlexBookingRoutingModule orionFlexBookingRoutingModule) {
        return new OrionFlexBookingRoutingModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory(orionFlexBookingRoutingModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> providePixelDimensionTransformer$orion_ui_release(OrionFlexBookingRoutingModule orionFlexBookingRoutingModule) {
        return (MADimensionSpecTransformer) i.e(orionFlexBookingRoutingModule.providePixelDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m918get() {
        return providePixelDimensionTransformer$orion_ui_release(this.module);
    }
}
