package com.disney.wdpro.ma.detail.ui.cancel.choose_party.di;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MACancelPartyModule_ProvideAssetTypeRendererFactory$ma_detail_ui_releaseFactory implements e<MAAssetTypeRendererFactory> {
    private final j<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final MACancelPartyModule module;

    private MACancelPartyModule_ProvideAssetTypeRendererFactory$ma_detail_ui_releaseFactory(MACancelPartyModule mACancelPartyModule, j<MADefaultAssetTypeRendererFactory> jVar) {
        this.module = mACancelPartyModule;
        this.defaultRenderersFactoryProvider = jVar;
    }

    public static MACancelPartyModule_ProvideAssetTypeRendererFactory$ma_detail_ui_releaseFactory create(MACancelPartyModule mACancelPartyModule, j<MADefaultAssetTypeRendererFactory> jVar) {
        return new MACancelPartyModule_ProvideAssetTypeRendererFactory$ma_detail_ui_releaseFactory(mACancelPartyModule, jVar);
    }

    public static MAAssetTypeRendererFactory provideAssetTypeRendererFactory$ma_detail_ui_release(MACancelPartyModule mACancelPartyModule, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) i.e(mACancelPartyModule.provideAssetTypeRendererFactory$ma_detail_ui_release(mADefaultAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetTypeRendererFactory m37get() {
        return provideAssetTypeRendererFactory$ma_detail_ui_release(this.module, (MADefaultAssetTypeRendererFactory) this.defaultRenderersFactoryProvider.get());
    }
}
