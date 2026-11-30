package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingPartyModule_ProvidePixelDimensionTransformer$ma_das_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final DasBookingPartyModule module;

    private DasBookingPartyModule_ProvidePixelDimensionTransformer$ma_das_ui_releaseFactory(DasBookingPartyModule dasBookingPartyModule) {
        this.module = dasBookingPartyModule;
    }

    public static DasBookingPartyModule_ProvidePixelDimensionTransformer$ma_das_ui_releaseFactory create(DasBookingPartyModule dasBookingPartyModule) {
        return new DasBookingPartyModule_ProvidePixelDimensionTransformer$ma_das_ui_releaseFactory(dasBookingPartyModule);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> providePixelDimensionTransformer$ma_das_ui_release(DasBookingPartyModule dasBookingPartyModule) {
        return (MADimensionSpecTransformer) i.e(dasBookingPartyModule.providePixelDimensionTransformer$ma_das_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m98get() {
        return providePixelDimensionTransformer$ma_das_ui_release(this.module);
    }
}
