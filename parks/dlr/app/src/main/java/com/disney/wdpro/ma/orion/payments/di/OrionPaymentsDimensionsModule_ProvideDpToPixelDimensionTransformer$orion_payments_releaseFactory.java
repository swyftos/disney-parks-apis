package com.disney.wdpro.ma.orion.payments.di;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionPaymentsDimensionsModule_ProvideDpToPixelDimensionTransformer$orion_payments_releaseFactory implements e<MADimensionToPixelTransformer> {
    private final OrionPaymentsDimensionsModule module;

    private OrionPaymentsDimensionsModule_ProvideDpToPixelDimensionTransformer$orion_payments_releaseFactory(OrionPaymentsDimensionsModule orionPaymentsDimensionsModule) {
        this.module = orionPaymentsDimensionsModule;
    }

    public static OrionPaymentsDimensionsModule_ProvideDpToPixelDimensionTransformer$orion_payments_releaseFactory create(OrionPaymentsDimensionsModule orionPaymentsDimensionsModule) {
        return new OrionPaymentsDimensionsModule_ProvideDpToPixelDimensionTransformer$orion_payments_releaseFactory(orionPaymentsDimensionsModule);
    }

    public static MADimensionToPixelTransformer provideDpToPixelDimensionTransformer$orion_payments_release(OrionPaymentsDimensionsModule orionPaymentsDimensionsModule) {
        return (MADimensionToPixelTransformer) i.e(orionPaymentsDimensionsModule.provideDpToPixelDimensionTransformer$orion_payments_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionToPixelTransformer m10get() {
        return provideDpToPixelDimensionTransformer$orion_payments_release(this.module);
    }
}
