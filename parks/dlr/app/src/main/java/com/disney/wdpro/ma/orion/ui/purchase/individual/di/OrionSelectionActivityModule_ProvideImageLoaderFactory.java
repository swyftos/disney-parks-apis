package com.disney.wdpro.ma.orion.ui.purchase.individual.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionActivityModule_ProvideImageLoaderFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultImageLoaderProvider;
    private final OrionSelectionActivityModule module;

    private OrionSelectionActivityModule_ProvideImageLoaderFactory(OrionSelectionActivityModule orionSelectionActivityModule, j<MADefaultImageLoader> jVar) {
        this.module = orionSelectionActivityModule;
        this.defaultImageLoaderProvider = jVar;
    }

    public static OrionSelectionActivityModule_ProvideImageLoaderFactory create(OrionSelectionActivityModule orionSelectionActivityModule, j<MADefaultImageLoader> jVar) {
        return new OrionSelectionActivityModule_ProvideImageLoaderFactory(orionSelectionActivityModule, jVar);
    }

    public static MAImageLoader provideImageLoader(OrionSelectionActivityModule orionSelectionActivityModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(orionSelectionActivityModule.provideImageLoader(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m772get() {
        return provideImageLoader(this.module, (MADefaultImageLoader) this.defaultImageLoaderProvider.get());
    }
}
