package com.disney.wdpro.mmdp.di.assets;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpAssetsModule_ProvideAssetTypeRendererFactory$mmdp_lib_releaseFactory implements e<MAAssetTypeRendererFactory> {
    private final j<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final MmdpAssetsModule module;

    private MmdpAssetsModule_ProvideAssetTypeRendererFactory$mmdp_lib_releaseFactory(MmdpAssetsModule mmdpAssetsModule, j<MADefaultAssetTypeRendererFactory> jVar) {
        this.module = mmdpAssetsModule;
        this.defaultRenderersFactoryProvider = jVar;
    }

    public static MmdpAssetsModule_ProvideAssetTypeRendererFactory$mmdp_lib_releaseFactory create(MmdpAssetsModule mmdpAssetsModule, j<MADefaultAssetTypeRendererFactory> jVar) {
        return new MmdpAssetsModule_ProvideAssetTypeRendererFactory$mmdp_lib_releaseFactory(mmdpAssetsModule, jVar);
    }

    public static MAAssetTypeRendererFactory provideAssetTypeRendererFactory$mmdp_lib_release(MmdpAssetsModule mmdpAssetsModule, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) i.e(mmdpAssetsModule.provideAssetTypeRendererFactory$mmdp_lib_release(mADefaultAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetTypeRendererFactory m168get() {
        return provideAssetTypeRendererFactory$mmdp_lib_release(this.module, (MADefaultAssetTypeRendererFactory) this.defaultRenderersFactoryProvider.get());
    }
}
