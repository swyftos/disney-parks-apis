package com.disney.wdpro.ma.das.ui.booking.primary_selection.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasPrimarySelectionModule_ProvidePixelDimensionTransformer$ma_das_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final DasPrimarySelectionModule module;

    private DasPrimarySelectionModule_ProvidePixelDimensionTransformer$ma_das_ui_releaseFactory(DasPrimarySelectionModule dasPrimarySelectionModule) {
        this.module = dasPrimarySelectionModule;
    }

    public static DasPrimarySelectionModule_ProvidePixelDimensionTransformer$ma_das_ui_releaseFactory create(DasPrimarySelectionModule dasPrimarySelectionModule) {
        return new DasPrimarySelectionModule_ProvidePixelDimensionTransformer$ma_das_ui_releaseFactory(dasPrimarySelectionModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> providePixelDimensionTransformer$ma_das_ui_release(DasPrimarySelectionModule dasPrimarySelectionModule) {
        return (MADimensionSpecTransformer) i.e(dasPrimarySelectionModule.providePixelDimensionTransformer$ma_das_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m110get() {
        return providePixelDimensionTransformer$ma_das_ui_release(this.module);
    }
}
