package com.disney.wdpro.hawkeye.ui.link.confirmation;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements sk0.b<HawkeyeLinkingConfirmationFragment> {
    private final j<MABannerFactory> bannerFactoryProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAViewModelFactory<f>> viewModelFactoryProvider;

    public static void a(HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment, MABannerFactory mABannerFactory) {
        hawkeyeLinkingConfirmationFragment.bannerFactory = mABannerFactory;
    }

    public static void b(HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        hawkeyeLinkingConfirmationFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void c(HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment, MAViewModelFactory<f> mAViewModelFactory) {
        hawkeyeLinkingConfirmationFragment.viewModelFactory = mAViewModelFactory;
    }
}
