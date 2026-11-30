package com.disney.wdpro.hawkeye.ui.link.pairing;

import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.support.assets.view.di.MAAssetViewImageRendererLoader;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements im0.b<HawkeyePairingFragment> {
    private final jm0.j<MAAccessibilityManager> accessibilityManagerProvider;
    private final jm0.j<MAAssetTypeRendererFactory> assetRendererProvider;
    private final jm0.j<MABannerFactory> bannerFactoryProvider;
    private final jm0.j<MAHeaderHelper> headerHelperProvider;
    private final jm0.j<MAImageLoader> imageLoaderProvider;
    private final jm0.j<dv.e.a> permissionsInvokerInputProvider;
    private final jm0.j<MAViewModelFactory<m>> viewModelFactoryProvider;

    public static void a(HawkeyePairingFragment hawkeyePairingFragment, MAAccessibilityManager mAAccessibilityManager) {
        hawkeyePairingFragment.accessibilityManager = mAAccessibilityManager;
    }

    public static void b(HawkeyePairingFragment hawkeyePairingFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        hawkeyePairingFragment.assetRenderer = mAAssetTypeRendererFactory;
    }

    public static void c(HawkeyePairingFragment hawkeyePairingFragment, MABannerFactory mABannerFactory) {
        hawkeyePairingFragment.bannerFactory = mABannerFactory;
    }

    public static void d(HawkeyePairingFragment hawkeyePairingFragment, MAHeaderHelper mAHeaderHelper) {
        hawkeyePairingFragment.headerHelper = mAHeaderHelper;
    }

    @MAAssetViewImageRendererLoader
    public static void e(HawkeyePairingFragment hawkeyePairingFragment, MAImageLoader mAImageLoader) {
        hawkeyePairingFragment.imageLoader = mAImageLoader;
    }

    public static void f(HawkeyePairingFragment hawkeyePairingFragment, dv.e.a aVar) {
        hawkeyePairingFragment.permissionsInvokerInput = aVar;
    }

    public static void g(HawkeyePairingFragment hawkeyePairingFragment, MAViewModelFactory<m> mAViewModelFactory) {
        hawkeyePairingFragment.viewModelFactory = mAViewModelFactory;
    }
}
