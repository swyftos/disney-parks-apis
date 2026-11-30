package com.disney.wdpro.ma.orion.ui.routing.purchase.individual.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionIndividualRoutingModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionIndividualRoutingModule module;

    private OrionIndividualRoutingModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory(OrionIndividualRoutingModule orionIndividualRoutingModule) {
        this.module = orionIndividualRoutingModule;
    }

    public static OrionIndividualRoutingModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory create(OrionIndividualRoutingModule orionIndividualRoutingModule) {
        return new OrionIndividualRoutingModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory(orionIndividualRoutingModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> providePixelDimensionTransformer$orion_ui_release(OrionIndividualRoutingModule orionIndividualRoutingModule) {
        return (MADimensionSpecTransformer) i.e(orionIndividualRoutingModule.providePixelDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m928get() {
        return providePixelDimensionTransformer$orion_ui_release(this.module);
    }
}
