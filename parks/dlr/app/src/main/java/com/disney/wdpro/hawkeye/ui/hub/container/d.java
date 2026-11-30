package com.disney.wdpro.hawkeye.ui.hub.container;

import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements sk0.b<c> {
    private final j<MABannerFactory> bannerFactoryProvider;
    private final j<ou.a<MALoaderLayout.Config>> loaderConfigurationProvider;
    private final j<gv.a> screenHeaderProvider;
    private final j<MAViewModelFactory<f>> viewModelFactoryProvider;

    public static void a(c cVar, MABannerFactory mABannerFactory) {
        cVar.bannerFactory = mABannerFactory;
    }

    public static void b(c cVar, ou.a<MALoaderLayout.Config> aVar) {
        cVar.loaderConfigurationProvider = aVar;
    }

    public static void c(c cVar, gv.a aVar) {
        cVar.screenHeader = aVar;
    }

    public static void d(c cVar, MAViewModelFactory<f> mAViewModelFactory) {
        cVar.viewModelFactory = mAViewModelFactory;
    }
}
