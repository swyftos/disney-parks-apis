package com.disney.wdpro.ma.orion.payments.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionPaymentsDimensionsModule_ProvideSpecTransformerToPixel$orion_payments_releaseFactory implements e<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> {
    private final OrionPaymentsDimensionsModule module;
    private final j<MADimensionToPixelTransformer> transformerProvider;

    private OrionPaymentsDimensionsModule_ProvideSpecTransformerToPixel$orion_payments_releaseFactory(OrionPaymentsDimensionsModule orionPaymentsDimensionsModule, j<MADimensionToPixelTransformer> jVar) {
        this.module = orionPaymentsDimensionsModule;
        this.transformerProvider = jVar;
    }

    public static OrionPaymentsDimensionsModule_ProvideSpecTransformerToPixel$orion_payments_releaseFactory create(OrionPaymentsDimensionsModule orionPaymentsDimensionsModule, j<MADimensionToPixelTransformer> jVar) {
        return new OrionPaymentsDimensionsModule_ProvideSpecTransformerToPixel$orion_payments_releaseFactory(orionPaymentsDimensionsModule, jVar);
    }

    public static MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideSpecTransformerToPixel$orion_payments_release(OrionPaymentsDimensionsModule orionPaymentsDimensionsModule, MADimensionToPixelTransformer mADimensionToPixelTransformer) {
        return (MADimensionSpecTransformer) i.e(orionPaymentsDimensionsModule.provideSpecTransformerToPixel$orion_payments_release(mADimensionToPixelTransformer));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> m11get() {
        return provideSpecTransformerToPixel$orion_payments_release(this.module, (MADimensionToPixelTransformer) this.transformerProvider.get());
    }
}
