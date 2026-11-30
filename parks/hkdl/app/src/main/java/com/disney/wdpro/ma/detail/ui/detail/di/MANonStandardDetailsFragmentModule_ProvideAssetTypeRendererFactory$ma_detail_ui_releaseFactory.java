package com.disney.wdpro.ma.detail.ui.detail.di;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MANonStandardDetailsFragmentModule_ProvideAssetTypeRendererFactory$ma_detail_ui_releaseFactory implements e<MAAssetTypeRendererFactory> {
    private final j<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final MANonStandardDetailsFragmentModule module;

    private MANonStandardDetailsFragmentModule_ProvideAssetTypeRendererFactory$ma_detail_ui_releaseFactory(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, j<MADefaultAssetTypeRendererFactory> jVar) {
        this.module = mANonStandardDetailsFragmentModule;
        this.defaultRenderersFactoryProvider = jVar;
    }

    public static MANonStandardDetailsFragmentModule_ProvideAssetTypeRendererFactory$ma_detail_ui_releaseFactory create(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, j<MADefaultAssetTypeRendererFactory> jVar) {
        return new MANonStandardDetailsFragmentModule_ProvideAssetTypeRendererFactory$ma_detail_ui_releaseFactory(mANonStandardDetailsFragmentModule, jVar);
    }

    public static MAAssetTypeRendererFactory provideAssetTypeRendererFactory$ma_detail_ui_release(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) i.e(mANonStandardDetailsFragmentModule.provideAssetTypeRendererFactory$ma_detail_ui_release(mADefaultAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetTypeRendererFactory m84get() {
        return provideAssetTypeRendererFactory$ma_detail_ui_release(this.module, (MADefaultAssetTypeRendererFactory) this.defaultRenderersFactoryProvider.get());
    }
}
