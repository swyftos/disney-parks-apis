package com.disney.wdpro.ma.orion.ui.hub.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionHubModule_ProvideImageLoaderFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultImageLoaderProvider;
    private final OrionHubModule module;

    private OrionHubModule_ProvideImageLoaderFactory(OrionHubModule orionHubModule, j<MADefaultImageLoader> jVar) {
        this.module = orionHubModule;
        this.defaultImageLoaderProvider = jVar;
    }

    public static OrionHubModule_ProvideImageLoaderFactory create(OrionHubModule orionHubModule, j<MADefaultImageLoader> jVar) {
        return new OrionHubModule_ProvideImageLoaderFactory(orionHubModule, jVar);
    }

    public static MAImageLoader provideImageLoader(OrionHubModule orionHubModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(orionHubModule.provideImageLoader(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m435get() {
        return provideImageLoader(this.module, (MADefaultImageLoader) this.defaultImageLoaderProvider.get());
    }
}
