package com.disney.wdpro.hawkeye.ui.hub.container.dlr;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements sk0.b<b> {
    private final j<MABannerFactory> bannerFactoryProvider;
    private final j<ou.a<MALoaderLayout.Config>> loaderConfigurationProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAViewModelFactory<f>> viewModelFactoryProvider;

    public static void a(b bVar, MABannerFactory mABannerFactory) {
        bVar.bannerFactory = mABannerFactory;
    }

    public static void b(b bVar, ou.a<MALoaderLayout.Config> aVar) {
        bVar.loaderConfigurationProvider = aVar;
    }

    public static void c(b bVar, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        bVar.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void d(b bVar, MAViewModelFactory<f> mAViewModelFactory) {
        bVar.viewModelFactory = mAViewModelFactory;
    }
}
