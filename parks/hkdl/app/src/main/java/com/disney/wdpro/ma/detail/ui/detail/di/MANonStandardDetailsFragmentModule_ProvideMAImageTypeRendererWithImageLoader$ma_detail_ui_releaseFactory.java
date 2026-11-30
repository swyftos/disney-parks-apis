package com.disney.wdpro.ma.detail.ui.detail.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MANonStandardDetailsFragmentModule_ProvideMAImageTypeRendererWithImageLoader$ma_detail_ui_releaseFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultLoaderProvider;
    private final MANonStandardDetailsFragmentModule module;

    private MANonStandardDetailsFragmentModule_ProvideMAImageTypeRendererWithImageLoader$ma_detail_ui_releaseFactory(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, j<MADefaultImageLoader> jVar) {
        this.module = mANonStandardDetailsFragmentModule;
        this.defaultLoaderProvider = jVar;
    }

    public static MANonStandardDetailsFragmentModule_ProvideMAImageTypeRendererWithImageLoader$ma_detail_ui_releaseFactory create(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, j<MADefaultImageLoader> jVar) {
        return new MANonStandardDetailsFragmentModule_ProvideMAImageTypeRendererWithImageLoader$ma_detail_ui_releaseFactory(mANonStandardDetailsFragmentModule, jVar);
    }

    public static MAImageLoader provideMAImageTypeRendererWithImageLoader$ma_detail_ui_release(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(mANonStandardDetailsFragmentModule.provideMAImageTypeRendererWithImageLoader$ma_detail_ui_release(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m92get() {
        return provideMAImageTypeRendererWithImageLoader$ma_detail_ui_release(this.module, (MADefaultImageLoader) this.defaultLoaderProvider.get());
    }
}
