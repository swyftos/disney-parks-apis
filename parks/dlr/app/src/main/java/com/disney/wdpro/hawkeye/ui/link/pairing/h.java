package com.disney.wdpro.hawkeye.ui.link.pairing;

import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.support.assets.view.di.MAAssetViewImageRendererLoader;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class h implements sk0.b<HawkeyePairingFragment> {
    private final tk0.j<MAAccessibilityManager> accessibilityManagerProvider;
    private final tk0.j<MAAssetTypeRendererFactory> assetRendererProvider;
    private final tk0.j<MABannerFactory> bannerFactoryProvider;
    private final tk0.j<MAHeaderHelper> headerHelperProvider;
    private final tk0.j<MAImageLoader> imageLoaderProvider;
    private final tk0.j<qu.e.a> permissionsInvokerInputProvider;
    private final tk0.j<MAViewModelFactory<m>> viewModelFactoryProvider;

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

    public static void f(HawkeyePairingFragment hawkeyePairingFragment, qu.e.a aVar) {
        hawkeyePairingFragment.permissionsInvokerInput = aVar;
    }

    public static void g(HawkeyePairingFragment hawkeyePairingFragment, MAViewModelFactory<m> mAViewModelFactory) {
        hawkeyePairingFragment.viewModelFactory = mAViewModelFactory;
    }
}
