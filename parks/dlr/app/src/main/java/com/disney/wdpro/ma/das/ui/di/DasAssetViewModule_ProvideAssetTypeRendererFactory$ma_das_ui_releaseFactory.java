package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasAssetViewModule_ProvideAssetTypeRendererFactory$ma_das_ui_releaseFactory implements e<MAAssetTypeRendererFactory> {
    private final j<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final DasAssetViewModule module;

    private DasAssetViewModule_ProvideAssetTypeRendererFactory$ma_das_ui_releaseFactory(DasAssetViewModule dasAssetViewModule, j<MADefaultAssetTypeRendererFactory> jVar) {
        this.module = dasAssetViewModule;
        this.defaultRenderersFactoryProvider = jVar;
    }

    public static DasAssetViewModule_ProvideAssetTypeRendererFactory$ma_das_ui_releaseFactory create(DasAssetViewModule dasAssetViewModule, j<MADefaultAssetTypeRendererFactory> jVar) {
        return new DasAssetViewModule_ProvideAssetTypeRendererFactory$ma_das_ui_releaseFactory(dasAssetViewModule, jVar);
    }

    public static MAAssetTypeRendererFactory provideAssetTypeRendererFactory$ma_das_ui_release(DasAssetViewModule dasAssetViewModule, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) i.e(dasAssetViewModule.provideAssetTypeRendererFactory$ma_das_ui_release(mADefaultAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetTypeRendererFactory m157get() {
        return provideAssetTypeRendererFactory$ma_das_ui_release(this.module, (MADefaultAssetTypeRendererFactory) this.defaultRenderersFactoryProvider.get());
    }
}
