package com.disney.wdpro.ma.detail.ui.detail.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MAParkPassDetailsFragmentModule_ProvideMAImageLoaderFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultImageLoaderProvider;
    private final MAParkPassDetailsFragmentModule module;

    private MAParkPassDetailsFragmentModule_ProvideMAImageLoaderFactory(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule, j<MADefaultImageLoader> jVar) {
        this.module = mAParkPassDetailsFragmentModule;
        this.defaultImageLoaderProvider = jVar;
    }

    public static MAParkPassDetailsFragmentModule_ProvideMAImageLoaderFactory create(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule, j<MADefaultImageLoader> jVar) {
        return new MAParkPassDetailsFragmentModule_ProvideMAImageLoaderFactory(mAParkPassDetailsFragmentModule, jVar);
    }

    public static MAImageLoader provideMAImageLoader(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(mAParkPassDetailsFragmentModule.provideMAImageLoader(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m101get() {
        return provideMAImageLoader(this.module, (MADefaultImageLoader) this.defaultImageLoaderProvider.get());
    }
}
