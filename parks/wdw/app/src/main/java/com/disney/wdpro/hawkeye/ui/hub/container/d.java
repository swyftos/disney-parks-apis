package com.disney.wdpro.hawkeye.ui.hub.container;

import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements im0.b<c> {
    private final j<MABannerFactory> bannerFactoryProvider;
    private final j<bv.a<MALoaderLayout.Config>> loaderConfigurationProvider;
    private final j<tv.a> screenHeaderProvider;
    private final j<MAViewModelFactory<f>> viewModelFactoryProvider;

    public static void a(c cVar, MABannerFactory mABannerFactory) {
        cVar.bannerFactory = mABannerFactory;
    }

    public static void b(c cVar, bv.a<MALoaderLayout.Config> aVar) {
        cVar.loaderConfigurationProvider = aVar;
    }

    public static void c(c cVar, tv.a aVar) {
        cVar.screenHeader = aVar;
    }

    public static void d(c cVar, MAViewModelFactory<f> mAViewModelFactory) {
        cVar.viewModelFactory = mAViewModelFactory;
    }
}
