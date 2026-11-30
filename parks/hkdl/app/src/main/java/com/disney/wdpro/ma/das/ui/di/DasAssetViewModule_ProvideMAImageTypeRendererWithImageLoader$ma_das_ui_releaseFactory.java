package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasAssetViewModule_ProvideMAImageTypeRendererWithImageLoader$ma_das_ui_releaseFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultLoaderProvider;
    private final DasAssetViewModule module;

    private DasAssetViewModule_ProvideMAImageTypeRendererWithImageLoader$ma_das_ui_releaseFactory(DasAssetViewModule dasAssetViewModule, j<MADefaultImageLoader> jVar) {
        this.module = dasAssetViewModule;
        this.defaultLoaderProvider = jVar;
    }

    public static DasAssetViewModule_ProvideMAImageTypeRendererWithImageLoader$ma_das_ui_releaseFactory create(DasAssetViewModule dasAssetViewModule, j<MADefaultImageLoader> jVar) {
        return new DasAssetViewModule_ProvideMAImageTypeRendererWithImageLoader$ma_das_ui_releaseFactory(dasAssetViewModule, jVar);
    }

    public static MAImageLoader provideMAImageTypeRendererWithImageLoader$ma_das_ui_release(DasAssetViewModule dasAssetViewModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(dasAssetViewModule.provideMAImageTypeRendererWithImageLoader$ma_das_ui_release(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m197get() {
        return provideMAImageTypeRendererWithImageLoader$ma_das_ui_release(this.module, (MADefaultImageLoader) this.defaultLoaderProvider.get());
    }
}
