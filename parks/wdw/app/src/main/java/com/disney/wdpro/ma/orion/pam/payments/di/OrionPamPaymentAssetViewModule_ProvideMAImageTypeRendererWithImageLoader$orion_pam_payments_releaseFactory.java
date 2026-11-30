package com.disney.wdpro.ma.orion.pam.payments.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionPamPaymentAssetViewModule_ProvideMAImageTypeRendererWithImageLoader$orion_pam_payments_releaseFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultLoaderProvider;
    private final OrionPamPaymentAssetViewModule module;

    private OrionPamPaymentAssetViewModule_ProvideMAImageTypeRendererWithImageLoader$orion_pam_payments_releaseFactory(OrionPamPaymentAssetViewModule orionPamPaymentAssetViewModule, j<MADefaultImageLoader> jVar) {
        this.module = orionPamPaymentAssetViewModule;
        this.defaultLoaderProvider = jVar;
    }

    public static OrionPamPaymentAssetViewModule_ProvideMAImageTypeRendererWithImageLoader$orion_pam_payments_releaseFactory create(OrionPamPaymentAssetViewModule orionPamPaymentAssetViewModule, j<MADefaultImageLoader> jVar) {
        return new OrionPamPaymentAssetViewModule_ProvideMAImageTypeRendererWithImageLoader$orion_pam_payments_releaseFactory(orionPamPaymentAssetViewModule, jVar);
    }

    public static MAImageLoader provideMAImageTypeRendererWithImageLoader$orion_pam_payments_release(OrionPamPaymentAssetViewModule orionPamPaymentAssetViewModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(orionPamPaymentAssetViewModule.provideMAImageTypeRendererWithImageLoader$orion_pam_payments_release(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m131get() {
        return provideMAImageTypeRendererWithImageLoader$orion_pam_payments_release(this.module, (MADefaultImageLoader) this.defaultLoaderProvider.get());
    }
}
