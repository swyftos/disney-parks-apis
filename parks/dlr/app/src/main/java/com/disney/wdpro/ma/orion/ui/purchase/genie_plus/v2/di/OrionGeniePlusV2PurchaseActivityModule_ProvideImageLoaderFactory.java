package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseActivityModule_ProvideImageLoaderFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultImageLoaderProvider;
    private final OrionGeniePlusV2PurchaseActivityModule module;

    private OrionGeniePlusV2PurchaseActivityModule_ProvideImageLoaderFactory(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule, j<MADefaultImageLoader> jVar) {
        this.module = orionGeniePlusV2PurchaseActivityModule;
        this.defaultImageLoaderProvider = jVar;
    }

    public static OrionGeniePlusV2PurchaseActivityModule_ProvideImageLoaderFactory create(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule, j<MADefaultImageLoader> jVar) {
        return new OrionGeniePlusV2PurchaseActivityModule_ProvideImageLoaderFactory(orionGeniePlusV2PurchaseActivityModule, jVar);
    }

    public static MAImageLoader provideImageLoader(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(orionGeniePlusV2PurchaseActivityModule.provideImageLoader(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m738get() {
        return provideImageLoader(this.module, (MADefaultImageLoader) this.defaultImageLoaderProvider.get());
    }
}
