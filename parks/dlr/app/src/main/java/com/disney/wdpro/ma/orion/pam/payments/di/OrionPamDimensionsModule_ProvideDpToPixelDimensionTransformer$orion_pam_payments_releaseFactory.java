package com.disney.wdpro.ma.orion.pam.payments.di;

import android.content.Context;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamDimensionsModule_ProvideDpToPixelDimensionTransformer$orion_pam_payments_releaseFactory implements e<MADimensionToPixelTransformer> {
    private final j<Context> contextProvider;
    private final OrionPamDimensionsModule module;

    private OrionPamDimensionsModule_ProvideDpToPixelDimensionTransformer$orion_pam_payments_releaseFactory(OrionPamDimensionsModule orionPamDimensionsModule, j<Context> jVar) {
        this.module = orionPamDimensionsModule;
        this.contextProvider = jVar;
    }

    public static OrionPamDimensionsModule_ProvideDpToPixelDimensionTransformer$orion_pam_payments_releaseFactory create(OrionPamDimensionsModule orionPamDimensionsModule, j<Context> jVar) {
        return new OrionPamDimensionsModule_ProvideDpToPixelDimensionTransformer$orion_pam_payments_releaseFactory(orionPamDimensionsModule, jVar);
    }

    public static MADimensionToPixelTransformer provideDpToPixelDimensionTransformer$orion_pam_payments_release(OrionPamDimensionsModule orionPamDimensionsModule, Context context) {
        return (MADimensionToPixelTransformer) i.e(orionPamDimensionsModule.provideDpToPixelDimensionTransformer$orion_pam_payments_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADimensionToPixelTransformer m127get() {
        return provideDpToPixelDimensionTransformer$orion_pam_payments_release(this.module, (Context) this.contextProvider.get());
    }
}
