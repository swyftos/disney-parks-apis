package com.disney.wdpro.ma.detail.ui.detail.di;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAParkPassDetailsFragmentModule_ProvideAssetTypeRendererFactory$ma_detail_ui_releaseFactory implements e<MAAssetTypeRendererFactory> {
    private final j<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final MAParkPassDetailsFragmentModule module;

    private MAParkPassDetailsFragmentModule_ProvideAssetTypeRendererFactory$ma_detail_ui_releaseFactory(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule, j<MADefaultAssetTypeRendererFactory> jVar) {
        this.module = mAParkPassDetailsFragmentModule;
        this.defaultRenderersFactoryProvider = jVar;
    }

    public static MAParkPassDetailsFragmentModule_ProvideAssetTypeRendererFactory$ma_detail_ui_releaseFactory create(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule, j<MADefaultAssetTypeRendererFactory> jVar) {
        return new MAParkPassDetailsFragmentModule_ProvideAssetTypeRendererFactory$ma_detail_ui_releaseFactory(mAParkPassDetailsFragmentModule, jVar);
    }

    public static MAAssetTypeRendererFactory provideAssetTypeRendererFactory$ma_detail_ui_release(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) i.e(mAParkPassDetailsFragmentModule.provideAssetTypeRendererFactory$ma_detail_ui_release(mADefaultAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetTypeRendererFactory m95get() {
        return provideAssetTypeRendererFactory$ma_detail_ui_release(this.module, (MADefaultAssetTypeRendererFactory) this.defaultRenderersFactoryProvider.get());
    }
}
