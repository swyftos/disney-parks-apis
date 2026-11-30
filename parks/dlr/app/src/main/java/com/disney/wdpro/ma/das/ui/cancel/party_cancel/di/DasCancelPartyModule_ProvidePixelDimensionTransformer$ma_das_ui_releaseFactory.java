package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasCancelPartyModule_ProvidePixelDimensionTransformer$ma_das_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final DasCancelPartyModule module;

    private DasCancelPartyModule_ProvidePixelDimensionTransformer$ma_das_ui_releaseFactory(DasCancelPartyModule dasCancelPartyModule) {
        this.module = dasCancelPartyModule;
    }

    public static DasCancelPartyModule_ProvidePixelDimensionTransformer$ma_das_ui_releaseFactory create(DasCancelPartyModule dasCancelPartyModule) {
        return new DasCancelPartyModule_ProvidePixelDimensionTransformer$ma_das_ui_releaseFactory(dasCancelPartyModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> providePixelDimensionTransformer$ma_das_ui_release(DasCancelPartyModule dasCancelPartyModule) {
        return (MADimensionSpecTransformer) i.e(dasCancelPartyModule.providePixelDimensionTransformer$ma_das_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m110get() {
        return providePixelDimensionTransformer$ma_das_ui_release(this.module);
    }
}
