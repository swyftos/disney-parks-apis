package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsActivityModule_ProvideImageLoaderFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultImageLoaderProvider;
    private final OrionFlexModsActivityModule module;

    private OrionFlexModsActivityModule_ProvideImageLoaderFactory(OrionFlexModsActivityModule orionFlexModsActivityModule, j<MADefaultImageLoader> jVar) {
        this.module = orionFlexModsActivityModule;
        this.defaultImageLoaderProvider = jVar;
    }

    public static OrionFlexModsActivityModule_ProvideImageLoaderFactory create(OrionFlexModsActivityModule orionFlexModsActivityModule, j<MADefaultImageLoader> jVar) {
        return new OrionFlexModsActivityModule_ProvideImageLoaderFactory(orionFlexModsActivityModule, jVar);
    }

    public static MAImageLoader provideImageLoader(OrionFlexModsActivityModule orionFlexModsActivityModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(orionFlexModsActivityModule.provideImageLoader(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m303get() {
        return provideImageLoader(this.module, (MADefaultImageLoader) this.defaultImageLoaderProvider.get());
    }
}
