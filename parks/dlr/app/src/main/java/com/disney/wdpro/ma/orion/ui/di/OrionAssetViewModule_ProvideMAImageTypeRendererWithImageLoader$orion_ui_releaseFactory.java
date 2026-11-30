package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionAssetViewModule_ProvideMAImageTypeRendererWithImageLoader$orion_ui_releaseFactory implements tk0.e<MAImageLoader> {
    private final tk0.j<MADefaultImageLoader> defaultLoaderProvider;
    private final OrionAssetViewModule module;

    private OrionAssetViewModule_ProvideMAImageTypeRendererWithImageLoader$orion_ui_releaseFactory(OrionAssetViewModule orionAssetViewModule, tk0.j<MADefaultImageLoader> jVar) {
        this.module = orionAssetViewModule;
        this.defaultLoaderProvider = jVar;
    }

    public static OrionAssetViewModule_ProvideMAImageTypeRendererWithImageLoader$orion_ui_releaseFactory create(OrionAssetViewModule orionAssetViewModule, tk0.j<MADefaultImageLoader> jVar) {
        return new OrionAssetViewModule_ProvideMAImageTypeRendererWithImageLoader$orion_ui_releaseFactory(orionAssetViewModule, jVar);
    }

    public static MAImageLoader provideMAImageTypeRendererWithImageLoader$orion_ui_release(OrionAssetViewModule orionAssetViewModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) tk0.i.e(orionAssetViewModule.provideMAImageTypeRendererWithImageLoader$orion_ui_release(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m195get() {
        return provideMAImageTypeRendererWithImageLoader$orion_ui_release(this.module, (MADefaultImageLoader) this.defaultLoaderProvider.get());
    }
}
