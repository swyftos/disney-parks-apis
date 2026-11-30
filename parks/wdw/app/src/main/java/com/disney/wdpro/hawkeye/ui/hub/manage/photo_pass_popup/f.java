package com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements im0.b<e> {
    private final jm0.j<MABannerFactory> bannerFactoryProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<MAHeaderHelper> headerHelperProvider;
    private final jm0.j<bv.a<MALoaderLayout.Config>> loaderConfigurationProvider;
    private final jm0.j<MAViewModelFactory<i>> viewModelFactoryProvider;

    public static void a(e eVar, MABannerFactory mABannerFactory) {
        eVar.bannerFactory = mABannerFactory;
    }

    public static void b(e eVar, o oVar) {
        eVar.crashHelper = oVar;
    }

    public static void c(e eVar, MAHeaderHelper mAHeaderHelper) {
        eVar.headerHelper = mAHeaderHelper;
    }

    public static void d(e eVar, bv.a<MALoaderLayout.Config> aVar) {
        eVar.loaderConfigurationProvider = aVar;
    }

    public static void e(e eVar, MAViewModelFactory<i> mAViewModelFactory) {
        eVar.viewModelFactory = mAViewModelFactory;
    }
}
