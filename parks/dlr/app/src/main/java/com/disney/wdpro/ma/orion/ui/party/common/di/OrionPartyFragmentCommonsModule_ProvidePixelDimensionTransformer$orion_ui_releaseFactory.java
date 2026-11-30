package com.disney.wdpro.ma.orion.ui.party.common.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyFragmentCommonsModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionPartyFragmentCommonsModule module;

    private OrionPartyFragmentCommonsModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule) {
        this.module = orionPartyFragmentCommonsModule;
    }

    public static OrionPartyFragmentCommonsModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory create(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule) {
        return new OrionPartyFragmentCommonsModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory(orionPartyFragmentCommonsModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> providePixelDimensionTransformer$orion_ui_release(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule) {
        return (MADimensionSpecTransformer) i.e(orionPartyFragmentCommonsModule.providePixelDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m669get() {
        return providePixelDimensionTransformer$orion_ui_release(this.module);
    }
}
