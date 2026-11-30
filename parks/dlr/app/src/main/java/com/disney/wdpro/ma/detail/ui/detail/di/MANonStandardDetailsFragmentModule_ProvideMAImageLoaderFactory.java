package com.disney.wdpro.ma.detail.ui.detail.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MANonStandardDetailsFragmentModule_ProvideMAImageLoaderFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultImageLoaderProvider;
    private final MANonStandardDetailsFragmentModule module;

    private MANonStandardDetailsFragmentModule_ProvideMAImageLoaderFactory(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, j<MADefaultImageLoader> jVar) {
        this.module = mANonStandardDetailsFragmentModule;
        this.defaultImageLoaderProvider = jVar;
    }

    public static MANonStandardDetailsFragmentModule_ProvideMAImageLoaderFactory create(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, j<MADefaultImageLoader> jVar) {
        return new MANonStandardDetailsFragmentModule_ProvideMAImageLoaderFactory(mANonStandardDetailsFragmentModule, jVar);
    }

    public static MAImageLoader provideMAImageLoader(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(mANonStandardDetailsFragmentModule.provideMAImageLoader(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m91get() {
        return provideMAImageLoader(this.module, (MADefaultImageLoader) this.defaultImageLoaderProvider.get());
    }
}
