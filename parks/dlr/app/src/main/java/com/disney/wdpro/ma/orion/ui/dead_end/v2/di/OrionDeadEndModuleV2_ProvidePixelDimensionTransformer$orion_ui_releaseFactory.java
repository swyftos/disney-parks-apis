package com.disney.wdpro.ma.orion.ui.dead_end.v2.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDeadEndModuleV2_ProvidePixelDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionDeadEndModuleV2 module;

    private OrionDeadEndModuleV2_ProvidePixelDimensionTransformer$orion_ui_releaseFactory(OrionDeadEndModuleV2 orionDeadEndModuleV2) {
        this.module = orionDeadEndModuleV2;
    }

    public static OrionDeadEndModuleV2_ProvidePixelDimensionTransformer$orion_ui_releaseFactory create(OrionDeadEndModuleV2 orionDeadEndModuleV2) {
        return new OrionDeadEndModuleV2_ProvidePixelDimensionTransformer$orion_ui_releaseFactory(orionDeadEndModuleV2);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> providePixelDimensionTransformer$orion_ui_release(OrionDeadEndModuleV2 orionDeadEndModuleV2) {
        return (MADimensionSpecTransformer) i.e(orionDeadEndModuleV2.providePixelDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m191get() {
        return providePixelDimensionTransformer$orion_ui_release(this.module);
    }
}
