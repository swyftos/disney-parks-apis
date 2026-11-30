package com.disney.wdpro.ma.orion.ui.pam.jam.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamJamPurchaseFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionPamJamPurchaseFragmentModule module;

    private OrionPamJamPurchaseFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule) {
        this.module = orionPamJamPurchaseFragmentModule;
    }

    public static OrionPamJamPurchaseFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory create(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule) {
        return new OrionPamJamPurchaseFragmentModule_ProvideDimensionTransformer$orion_ui_releaseFactory(orionPamJamPurchaseFragmentModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$orion_ui_release(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule) {
        return (MADimensionSpecTransformer) i.e(orionPamJamPurchaseFragmentModule.provideDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m558get() {
        return provideDimensionTransformer$orion_ui_release(this.module);
    }
}
