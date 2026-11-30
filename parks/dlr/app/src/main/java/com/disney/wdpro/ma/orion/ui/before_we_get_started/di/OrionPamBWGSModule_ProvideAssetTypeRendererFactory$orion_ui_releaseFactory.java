package com.disney.wdpro.ma.orion.ui.before_we_get_started.di;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamBWGSModule_ProvideAssetTypeRendererFactory$orion_ui_releaseFactory implements e<MAAssetTypeRendererFactory> {
    private final j<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final OrionPamBWGSModule module;

    private OrionPamBWGSModule_ProvideAssetTypeRendererFactory$orion_ui_releaseFactory(OrionPamBWGSModule orionPamBWGSModule, j<MADefaultAssetTypeRendererFactory> jVar) {
        this.module = orionPamBWGSModule;
        this.defaultRenderersFactoryProvider = jVar;
    }

    public static OrionPamBWGSModule_ProvideAssetTypeRendererFactory$orion_ui_releaseFactory create(OrionPamBWGSModule orionPamBWGSModule, j<MADefaultAssetTypeRendererFactory> jVar) {
        return new OrionPamBWGSModule_ProvideAssetTypeRendererFactory$orion_ui_releaseFactory(orionPamBWGSModule, jVar);
    }

    public static MAAssetTypeRendererFactory provideAssetTypeRendererFactory$orion_ui_release(OrionPamBWGSModule orionPamBWGSModule, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) i.e(orionPamBWGSModule.provideAssetTypeRendererFactory$orion_ui_release(mADefaultAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetTypeRendererFactory m1get() {
        return provideAssetTypeRendererFactory$orion_ui_release(this.module, (MADefaultAssetTypeRendererFactory) this.defaultRenderersFactoryProvider.get());
    }
}
