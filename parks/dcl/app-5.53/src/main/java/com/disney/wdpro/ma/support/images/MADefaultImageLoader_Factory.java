package com.disney.wdpro.ma.support.images;

import com.disney.wdpro.ma.support.images.peptasia.MAImagePeptasiaLoader;
import com.disney.wdpro.ma.support.images.resource.MAResourceLoader;
import com.disney.wdpro.ma.support.images.url.MAImageUrlLoader;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MADefaultImageLoader_Factory implements Factory<MADefaultImageLoader> {
    private final Provider<MAImageUrlLoader> imageUrlLoaderProvider;
    private final Provider<MAImagePeptasiaLoader> peptasiaLoaderProvider;
    private final Provider<MAResourceLoader> resourceImageLoaderProvider;

    public MADefaultImageLoader_Factory(Provider<MAImageUrlLoader> provider, Provider<MAResourceLoader> provider2, Provider<MAImagePeptasiaLoader> provider3) {
        this.imageUrlLoaderProvider = provider;
        this.resourceImageLoaderProvider = provider2;
        this.peptasiaLoaderProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultImageLoader m9771get() {
        return newInstance((MAImageUrlLoader) this.imageUrlLoaderProvider.get(), (MAResourceLoader) this.resourceImageLoaderProvider.get(), (MAImagePeptasiaLoader) this.peptasiaLoaderProvider.get());
    }

    public static MADefaultImageLoader_Factory create(Provider<MAImageUrlLoader> provider, Provider<MAResourceLoader> provider2, Provider<MAImagePeptasiaLoader> provider3) {
        return new MADefaultImageLoader_Factory(provider, provider2, provider3);
    }

    public static MADefaultImageLoader newInstance(MAImageUrlLoader mAImageUrlLoader, MAResourceLoader mAResourceLoader, MAImagePeptasiaLoader mAImagePeptasiaLoader) {
        return new MADefaultImageLoader(mAImageUrlLoader, mAResourceLoader, mAImagePeptasiaLoader);
    }
}
