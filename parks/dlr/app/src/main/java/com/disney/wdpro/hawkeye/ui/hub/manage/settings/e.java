package com.disney.wdpro.hawkeye.ui.hub.manage.settings;

import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements sk0.b<d> {
    private final tk0.j<MABannerFactory> bannerFactoryProvider;
    private final tk0.j<MAViewModelFactory<p>> viewModelFactoryProvider;

    public static void a(d dVar, MABannerFactory mABannerFactory) {
        dVar.bannerFactory = mABannerFactory;
    }

    public static void b(d dVar, MAViewModelFactory<p> mAViewModelFactory) {
        dVar.viewModelFactory = mAViewModelFactory;
    }
}
