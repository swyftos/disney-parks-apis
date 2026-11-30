package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsScreenConfig;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexModsReviewDetailsFragment_MembersInjector implements im0.b<OrionFlexModsReviewDetailsFragment> {
    private final jm0.j<MAAssetTypeRendererFactory> assetRendererFactoryProvider;
    private final jm0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final jm0.j<OrionFlexModsReviewDetailsScreenConfig> screenConfigProvider;
    private final jm0.j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<MAViewModelFactory<OrionFlexModsReviewDetailsViewModel>> viewModelFactoryProvider;

    private OrionFlexModsReviewDetailsFragment_MembersInjector(jm0.j<MAViewModelFactory<OrionFlexModsReviewDetailsViewModel>> jVar, jm0.j<x> jVar2, jm0.j<MAAssetTypeRendererFactory> jVar3, jm0.j<ScreenNavigationHelper> jVar4, jm0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar5, jm0.j<OrionFlexModsReviewDetailsScreenConfig> jVar6) {
        this.viewModelFactoryProvider = jVar;
        this.timeProvider = jVar2;
        this.assetRendererFactoryProvider = jVar3;
        this.screenNavigationHelperProvider = jVar4;
        this.bannerFactoryProvider = jVar5;
        this.screenConfigProvider = jVar6;
    }

    public static im0.b<OrionFlexModsReviewDetailsFragment> create(jm0.j<MAViewModelFactory<OrionFlexModsReviewDetailsViewModel>> jVar, jm0.j<x> jVar2, jm0.j<MAAssetTypeRendererFactory> jVar3, jm0.j<ScreenNavigationHelper> jVar4, jm0.j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar5, jm0.j<OrionFlexModsReviewDetailsScreenConfig> jVar6) {
        return new OrionFlexModsReviewDetailsFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static void injectAssetRendererFactory(OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionFlexModsReviewDetailsFragment.assetRendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectBannerFactory(OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment, BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        orionFlexModsReviewDetailsFragment.bannerFactory = bannerFactory;
    }

    public static void injectScreenConfig(OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment, OrionFlexModsReviewDetailsScreenConfig orionFlexModsReviewDetailsScreenConfig) {
        orionFlexModsReviewDetailsFragment.screenConfig = orionFlexModsReviewDetailsScreenConfig;
    }

    public static void injectScreenNavigationHelper(OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment, ScreenNavigationHelper screenNavigationHelper) {
        orionFlexModsReviewDetailsFragment.screenNavigationHelper = screenNavigationHelper;
    }

    public static void injectTime(OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment, x xVar) {
        orionFlexModsReviewDetailsFragment.time = xVar;
    }

    public static void injectViewModelFactory(OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment, MAViewModelFactory<OrionFlexModsReviewDetailsViewModel> mAViewModelFactory) {
        orionFlexModsReviewDetailsFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment) {
        injectViewModelFactory(orionFlexModsReviewDetailsFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectTime(orionFlexModsReviewDetailsFragment, (x) this.timeProvider.get());
        injectAssetRendererFactory(orionFlexModsReviewDetailsFragment, (MAAssetTypeRendererFactory) this.assetRendererFactoryProvider.get());
        injectScreenNavigationHelper(orionFlexModsReviewDetailsFragment, (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
        injectBannerFactory(orionFlexModsReviewDetailsFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectScreenConfig(orionFlexModsReviewDetailsFragment, (OrionFlexModsReviewDetailsScreenConfig) this.screenConfigProvider.get());
    }
}
