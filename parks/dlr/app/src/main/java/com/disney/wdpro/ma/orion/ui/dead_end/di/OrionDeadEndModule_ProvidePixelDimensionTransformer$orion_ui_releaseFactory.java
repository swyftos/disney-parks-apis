package com.disney.wdpro.ma.orion.ui.dead_end.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDeadEndModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionDeadEndModule module;

    private OrionDeadEndModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory(OrionDeadEndModule orionDeadEndModule) {
        this.module = orionDeadEndModule;
    }

    public static OrionDeadEndModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory create(OrionDeadEndModule orionDeadEndModule) {
        return new OrionDeadEndModule_ProvidePixelDimensionTransformer$orion_ui_releaseFactory(orionDeadEndModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> providePixelDimensionTransformer$orion_ui_release(OrionDeadEndModule orionDeadEndModule) {
        return (MADimensionSpecTransformer) i.e(orionDeadEndModule.providePixelDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m186get() {
        return providePixelDimensionTransformer$orion_ui_release(this.module);
    }
}
