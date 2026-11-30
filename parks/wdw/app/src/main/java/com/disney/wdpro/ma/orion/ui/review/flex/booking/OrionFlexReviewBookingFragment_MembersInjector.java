package com.disney.wdpro.ma.orion.ui.review.flex.booking;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.review_selection.config.MAReviewSelectionScreenConfig;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexReviewBookingFragment_MembersInjector implements im0.b<OrionFlexReviewBookingFragment> {
    private final jm0.j<MAAssetTypeRendererFactory> assetRendererFactoryProvider;
    private final jm0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<MAReviewSelectionScreenConfig> screenConfigProvider;
    private final jm0.j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<MAViewModelFactory<OrionFlexReviewBookingViewModel>> viewModelFactoryProvider;

    private OrionFlexReviewBookingFragment_MembersInjector(jm0.j<MAViewModelFactory<OrionFlexReviewBookingViewModel>> jVar, jm0.j<x> jVar2, jm0.j<MAAssetTypeRendererFactory> jVar3, jm0.j<ScreenNavigationHelper> jVar4, jm0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar5, jm0.j<MAReviewSelectionScreenConfig> jVar6, jm0.j<com.disney.wdpro.analytics.o> jVar7) {
        this.viewModelFactoryProvider = jVar;
        this.timeProvider = jVar2;
        this.assetRendererFactoryProvider = jVar3;
        this.screenNavigationHelperProvider = jVar4;
        this.bannerFactoryProvider = jVar5;
        this.screenConfigProvider = jVar6;
        this.crashHelperProvider = jVar7;
    }

    public static im0.b<OrionFlexReviewBookingFragment> create(jm0.j<MAViewModelFactory<OrionFlexReviewBookingViewModel>> jVar, jm0.j<x> jVar2, jm0.j<MAAssetTypeRendererFactory> jVar3, jm0.j<ScreenNavigationHelper> jVar4, jm0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar5, jm0.j<MAReviewSelectionScreenConfig> jVar6, jm0.j<com.disney.wdpro.analytics.o> jVar7) {
        return new OrionFlexReviewBookingFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static void injectAssetRendererFactory(OrionFlexReviewBookingFragment orionFlexReviewBookingFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionFlexReviewBookingFragment.assetRendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectBannerFactory(OrionFlexReviewBookingFragment orionFlexReviewBookingFragment, BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        orionFlexReviewBookingFragment.bannerFactory = bannerFactory;
    }

    public static void injectCrashHelper(OrionFlexReviewBookingFragment orionFlexReviewBookingFragment, com.disney.wdpro.analytics.o oVar) {
        orionFlexReviewBookingFragment.crashHelper = oVar;
    }

    public static void injectScreenConfig(OrionFlexReviewBookingFragment orionFlexReviewBookingFragment, MAReviewSelectionScreenConfig mAReviewSelectionScreenConfig) {
        orionFlexReviewBookingFragment.screenConfig = mAReviewSelectionScreenConfig;
    }

    public static void injectScreenNavigationHelper(OrionFlexReviewBookingFragment orionFlexReviewBookingFragment, ScreenNavigationHelper screenNavigationHelper) {
        orionFlexReviewBookingFragment.screenNavigationHelper = screenNavigationHelper;
    }

    public static void injectTime(OrionFlexReviewBookingFragment orionFlexReviewBookingFragment, x xVar) {
        orionFlexReviewBookingFragment.time = xVar;
    }

    public static void injectViewModelFactory(OrionFlexReviewBookingFragment orionFlexReviewBookingFragment, MAViewModelFactory<OrionFlexReviewBookingViewModel> mAViewModelFactory) {
        orionFlexReviewBookingFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionFlexReviewBookingFragment orionFlexReviewBookingFragment) {
        injectViewModelFactory(orionFlexReviewBookingFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectTime(orionFlexReviewBookingFragment, (x) this.timeProvider.get());
        injectAssetRendererFactory(orionFlexReviewBookingFragment, (MAAssetTypeRendererFactory) this.assetRendererFactoryProvider.get());
        injectScreenNavigationHelper(orionFlexReviewBookingFragment, (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
        injectBannerFactory(orionFlexReviewBookingFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectScreenConfig(orionFlexReviewBookingFragment, (MAReviewSelectionScreenConfig) this.screenConfigProvider.get());
        injectCrashHelper(orionFlexReviewBookingFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
