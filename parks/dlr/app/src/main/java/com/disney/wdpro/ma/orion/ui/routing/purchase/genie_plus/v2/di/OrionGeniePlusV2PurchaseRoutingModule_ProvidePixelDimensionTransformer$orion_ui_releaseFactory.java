package com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseRoutingModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionGeniePlusV2PurchaseRoutingModule module;

    private OrionGeniePlusV2PurchaseRoutingModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory(OrionGeniePlusV2PurchaseRoutingModule orionGeniePlusV2PurchaseRoutingModule) {
        this.module = orionGeniePlusV2PurchaseRoutingModule;
    }

    public static OrionGeniePlusV2PurchaseRoutingModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory create(OrionGeniePlusV2PurchaseRoutingModule orionGeniePlusV2PurchaseRoutingModule) {
        return new OrionGeniePlusV2PurchaseRoutingModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory(orionGeniePlusV2PurchaseRoutingModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> providePixelDimensionTransformer$orion_ui_release(OrionGeniePlusV2PurchaseRoutingModule orionGeniePlusV2PurchaseRoutingModule) {
        return (MADimensionSpecTransformer) i.e(orionGeniePlusV2PurchaseRoutingModule.providePixelDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m923get() {
        return providePixelDimensionTransformer$orion_ui_release(this.module);
    }
}
