package com.disney.wdpro.mmdp.di.assets;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpAssetsModule_ProvideMAImageTypeRendererWithImageLoader$mmdp_lib_releaseFactory implements e<MAImageLoader> {
    private final j<MADefaultImageLoader> defaultLoaderProvider;
    private final MmdpAssetsModule module;

    private MmdpAssetsModule_ProvideMAImageTypeRendererWithImageLoader$mmdp_lib_releaseFactory(MmdpAssetsModule mmdpAssetsModule, j<MADefaultImageLoader> jVar) {
        this.module = mmdpAssetsModule;
        this.defaultLoaderProvider = jVar;
    }

    public static MmdpAssetsModule_ProvideMAImageTypeRendererWithImageLoader$mmdp_lib_releaseFactory create(MmdpAssetsModule mmdpAssetsModule, j<MADefaultImageLoader> jVar) {
        return new MmdpAssetsModule_ProvideMAImageTypeRendererWithImageLoader$mmdp_lib_releaseFactory(mmdpAssetsModule, jVar);
    }

    public static MAImageLoader provideMAImageTypeRendererWithImageLoader$mmdp_lib_release(MmdpAssetsModule mmdpAssetsModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) i.e(mmdpAssetsModule.provideMAImageTypeRendererWithImageLoader$mmdp_lib_release(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m170get() {
        return provideMAImageTypeRendererWithImageLoader$mmdp_lib_release(this.module, (MADefaultImageLoader) this.defaultLoaderProvider.get());
    }
}
