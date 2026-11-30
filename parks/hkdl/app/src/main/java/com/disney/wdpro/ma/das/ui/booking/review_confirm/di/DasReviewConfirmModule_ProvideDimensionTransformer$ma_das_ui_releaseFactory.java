package com.disney.wdpro.ma.das.ui.booking.review_confirm.di;

import com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmFragment;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasReviewConfirmModule_ProvideDimensionTransformer$ma_das_ui_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final j<DasReviewConfirmFragment> fragmentProvider;
    private final DasReviewConfirmModule module;

    private DasReviewConfirmModule_ProvideDimensionTransformer$ma_das_ui_releaseFactory(DasReviewConfirmModule dasReviewConfirmModule, j<DasReviewConfirmFragment> jVar) {
        this.module = dasReviewConfirmModule;
        this.fragmentProvider = jVar;
    }

    public static DasReviewConfirmModule_ProvideDimensionTransformer$ma_das_ui_releaseFactory create(DasReviewConfirmModule dasReviewConfirmModule, j<DasReviewConfirmFragment> jVar) {
        return new DasReviewConfirmModule_ProvideDimensionTransformer$ma_das_ui_releaseFactory(dasReviewConfirmModule, jVar);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$ma_das_ui_release(DasReviewConfirmModule dasReviewConfirmModule, DasReviewConfirmFragment dasReviewConfirmFragment) {
        return (MADimensionSpecTransformer) i.e(dasReviewConfirmModule.provideDimensionTransformer$ma_das_ui_release(dasReviewConfirmFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m125get() {
        return provideDimensionTransformer$ma_das_ui_release(this.module, (DasReviewConfirmFragment) this.fragmentProvider.get());
    }
}
