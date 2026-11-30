package com.disney.wdpro.ma.orion.ui.select_time.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectATimeModule_ProvideDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionSelectATimeModule module;

    private OrionSelectATimeModule_ProvideDimensionTransformer$orion_ui_releaseFactory(OrionSelectATimeModule orionSelectATimeModule) {
        this.module = orionSelectATimeModule;
    }

    public static OrionSelectATimeModule_ProvideDimensionTransformer$orion_ui_releaseFactory create(OrionSelectATimeModule orionSelectATimeModule) {
        return new OrionSelectATimeModule_ProvideDimensionTransformer$orion_ui_releaseFactory(orionSelectATimeModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$orion_ui_release(OrionSelectATimeModule orionSelectATimeModule) {
        return (MADimensionSpecTransformer) i.e(orionSelectATimeModule.provideDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m946get() {
        return provideDimensionTransformer$orion_ui_release(this.module);
    }
}
