package com.disney.wdpro.ma.support.images;

import com.disney.wdpro.ma.support.images.peptasia.MAImagePeptasiaLoader;
import com.disney.wdpro.ma.support.images.resource.MAResourceLoader;
import com.disney.wdpro.ma.support.images.url.MAImageUrlLoader;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class MADefaultImageLoader_Factory implements e<MADefaultImageLoader> {
    private final j<MAImageUrlLoader> imageUrlLoaderProvider;
    private final j<MAImagePeptasiaLoader> peptasiaLoaderProvider;
    private final j<MAResourceLoader> resourceImageLoaderProvider;

    private MADefaultImageLoader_Factory(j<MAImageUrlLoader> jVar, j<MAResourceLoader> jVar2, j<MAImagePeptasiaLoader> jVar3) {
        this.imageUrlLoaderProvider = jVar;
        this.resourceImageLoaderProvider = jVar2;
        this.peptasiaLoaderProvider = jVar3;
    }

    public static MADefaultImageLoader_Factory create(j<MAImageUrlLoader> jVar, j<MAResourceLoader> jVar2, j<MAImagePeptasiaLoader> jVar3) {
        return new MADefaultImageLoader_Factory(jVar, jVar2, jVar3);
    }

    public static MADefaultImageLoader newInstance(MAImageUrlLoader mAImageUrlLoader, MAResourceLoader mAResourceLoader, MAImagePeptasiaLoader mAImagePeptasiaLoader) {
        return new MADefaultImageLoader(mAImageUrlLoader, mAResourceLoader, mAImagePeptasiaLoader);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultImageLoader m11get() {
        return newInstance((MAImageUrlLoader) this.imageUrlLoaderProvider.get(), (MAResourceLoader) this.resourceImageLoaderProvider.get(), (MAImagePeptasiaLoader) this.peptasiaLoaderProvider.get());
    }
}
