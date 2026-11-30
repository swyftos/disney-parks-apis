package com.disney.wdpro.ma.orion.ui.confirm.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionConfirmedModule_ProvideDimensionTransformer$orion_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionSelectionConfirmedModule module;

    private OrionSelectionConfirmedModule_ProvideDimensionTransformer$orion_ui_releaseFactory(OrionSelectionConfirmedModule orionSelectionConfirmedModule) {
        this.module = orionSelectionConfirmedModule;
    }

    public static OrionSelectionConfirmedModule_ProvideDimensionTransformer$orion_ui_releaseFactory create(OrionSelectionConfirmedModule orionSelectionConfirmedModule) {
        return new OrionSelectionConfirmedModule_ProvideDimensionTransformer$orion_ui_releaseFactory(orionSelectionConfirmedModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$orion_ui_release(OrionSelectionConfirmedModule orionSelectionConfirmedModule) {
        return (MADimensionSpecTransformer) i.e(orionSelectionConfirmedModule.provideDimensionTransformer$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m63get() {
        return provideDimensionTransformer$orion_ui_release(this.module);
    }
}
