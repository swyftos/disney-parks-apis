package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewAndConfirmActivityModule_ProvideImageLoaderFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultImageLoaderProvider;
    private final OrionFlexModsReviewAndConfirmActivityModule module;

    private OrionFlexModsReviewAndConfirmActivityModule_ProvideImageLoaderFactory(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, j<MADefaultImageLoader> jVar) {
        this.module = orionFlexModsReviewAndConfirmActivityModule;
        this.defaultImageLoaderProvider = jVar;
    }

    public static OrionFlexModsReviewAndConfirmActivityModule_ProvideImageLoaderFactory create(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, j<MADefaultImageLoader> jVar) {
        return new OrionFlexModsReviewAndConfirmActivityModule_ProvideImageLoaderFactory(orionFlexModsReviewAndConfirmActivityModule, jVar);
    }

    public static MAImageLoader provideImageLoader(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(orionFlexModsReviewAndConfirmActivityModule.provideImageLoader(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m352get() {
        return provideImageLoader(this.module, (MADefaultImageLoader) this.defaultImageLoaderProvider.get());
    }
}
