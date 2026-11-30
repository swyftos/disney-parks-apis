package com.disney.wdpro.ma.orion.pam.payments.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionPamDimensionsModule_ProvideSpecTransformerToPixel$orion_pam_payments_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionPamDimensionsModule module;
    private final j<MADimensionToPixelTransformer> transformerProvider;

    private OrionPamDimensionsModule_ProvideSpecTransformerToPixel$orion_pam_payments_releaseFactory(OrionPamDimensionsModule orionPamDimensionsModule, j<MADimensionToPixelTransformer> jVar) {
        this.module = orionPamDimensionsModule;
        this.transformerProvider = jVar;
    }

    public static OrionPamDimensionsModule_ProvideSpecTransformerToPixel$orion_pam_payments_releaseFactory create(OrionPamDimensionsModule orionPamDimensionsModule, j<MADimensionToPixelTransformer> jVar) {
        return new OrionPamDimensionsModule_ProvideSpecTransformerToPixel$orion_pam_payments_releaseFactory(orionPamDimensionsModule, jVar);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideSpecTransformerToPixel$orion_pam_payments_release(OrionPamDimensionsModule orionPamDimensionsModule, MADimensionToPixelTransformer mADimensionToPixelTransformer) {
        return (MADimensionSpecTransformer) i.e(orionPamDimensionsModule.provideSpecTransformerToPixel$orion_pam_payments_release(mADimensionToPixelTransformer));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m128get() {
        return provideSpecTransformerToPixel$orion_pam_payments_release(this.module, (MADimensionToPixelTransformer) this.transformerProvider.get());
    }
}
