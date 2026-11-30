package com.disney.wdpro.ma.orion.payments.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionPaymentAssetViewModule_ProvideMAImageTypeRendererWithImageLoader$orion_payments_releaseFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultLoaderProvider;
    private final OrionPaymentAssetViewModule module;

    private OrionPaymentAssetViewModule_ProvideMAImageTypeRendererWithImageLoader$orion_payments_releaseFactory(OrionPaymentAssetViewModule orionPaymentAssetViewModule, j<MADefaultImageLoader> jVar) {
        this.module = orionPaymentAssetViewModule;
        this.defaultLoaderProvider = jVar;
    }

    public static OrionPaymentAssetViewModule_ProvideMAImageTypeRendererWithImageLoader$orion_payments_releaseFactory create(OrionPaymentAssetViewModule orionPaymentAssetViewModule, j<MADefaultImageLoader> jVar) {
        return new OrionPaymentAssetViewModule_ProvideMAImageTypeRendererWithImageLoader$orion_payments_releaseFactory(orionPaymentAssetViewModule, jVar);
    }

    public static MAImageLoader provideMAImageTypeRendererWithImageLoader$orion_payments_release(OrionPaymentAssetViewModule orionPaymentAssetViewModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(orionPaymentAssetViewModule.provideMAImageTypeRendererWithImageLoader$orion_payments_release(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m9get() {
        return provideMAImageTypeRendererWithImageLoader$orion_payments_release(this.module, (MADefaultImageLoader) this.defaultLoaderProvider.get());
    }
}
