package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionAssetViewModule_ProvideAssetTypeRendererFactory$orion_ui_releaseFactory implements tk0.e<MAAssetTypeRendererFactory> {
    private final tk0.j<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final OrionAssetViewModule module;

    private OrionAssetViewModule_ProvideAssetTypeRendererFactory$orion_ui_releaseFactory(OrionAssetViewModule orionAssetViewModule, tk0.j<MADefaultAssetTypeRendererFactory> jVar) {
        this.module = orionAssetViewModule;
        this.defaultRenderersFactoryProvider = jVar;
    }

    public static OrionAssetViewModule_ProvideAssetTypeRendererFactory$orion_ui_releaseFactory create(OrionAssetViewModule orionAssetViewModule, tk0.j<MADefaultAssetTypeRendererFactory> jVar) {
        return new OrionAssetViewModule_ProvideAssetTypeRendererFactory$orion_ui_releaseFactory(orionAssetViewModule, jVar);
    }

    public static MAAssetTypeRendererFactory provideAssetTypeRendererFactory$orion_ui_release(OrionAssetViewModule orionAssetViewModule, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) tk0.i.e(orionAssetViewModule.provideAssetTypeRendererFactory$orion_ui_release(mADefaultAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetTypeRendererFactory m194get() {
        return provideAssetTypeRendererFactory$orion_ui_release(this.module, (MADefaultAssetTypeRendererFactory) this.defaultRenderersFactoryProvider.get());
    }
}
