package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAReplacementOptionsFragmentModule_ProvideMAImageLoaderFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultImageLoaderProvider;
    private final MAReplacementOptionsFragmentModule module;

    private MAReplacementOptionsFragmentModule_ProvideMAImageLoaderFactory(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule, j<MADefaultImageLoader> jVar) {
        this.module = mAReplacementOptionsFragmentModule;
        this.defaultImageLoaderProvider = jVar;
    }

    public static MAReplacementOptionsFragmentModule_ProvideMAImageLoaderFactory create(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule, j<MADefaultImageLoader> jVar) {
        return new MAReplacementOptionsFragmentModule_ProvideMAImageLoaderFactory(mAReplacementOptionsFragmentModule, jVar);
    }

    public static MAImageLoader provideMAImageLoader(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(mAReplacementOptionsFragmentModule.provideMAImageLoader(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m130get() {
        return provideMAImageLoader(this.module, (MADefaultImageLoader) this.defaultImageLoaderProvider.get());
    }
}
