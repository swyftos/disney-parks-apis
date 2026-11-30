package com.disney.wdpro.mmdp.landing.ui;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.mmdp.common.MmdpBaseFragment_MembersInjector;
import com.disney.wdpro.mmdp.common.lottie.MmdpLottieAnimationCompositionOwner;
import com.disney.wdpro.mmdp.common.lottie.cache_warmer.MmdpLottieAnimationCacheWarmer;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderActions;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.landing.di.MmdpLandingFragmentModule;
import javax.inject.Named;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLandingFragment_MembersInjector implements sk0.b<MmdpLandingFragment> {
    private final j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> bannerFactoryProvider;
    private final j<HeaderActions> baseHeaderActionsProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.commons.adapter.e<g>> featureListAdapterProvider;
    private final j<MmdpLottieAnimationCacheWarmer> lottieAnimationCacheWarmerProvider;
    private final j<MmdpLottieAnimationCompositionOwner> lottieAnimationCompositionOwnerProvider;
    private final j<ViewModelFactory<MmdpLandingViewModel>> mmdpLandingViewModelFactoryProvider;

    private MmdpLandingFragment_MembersInjector(j<HeaderActions> jVar, j<ViewModelFactory<MmdpLandingViewModel>> jVar2, j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> jVar3, j<o> jVar4, j<MmdpLottieAnimationCompositionOwner> jVar5, j<MmdpLottieAnimationCacheWarmer> jVar6, j<com.disney.wdpro.commons.adapter.e<g>> jVar7) {
        this.baseHeaderActionsProvider = jVar;
        this.mmdpLandingViewModelFactoryProvider = jVar2;
        this.bannerFactoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.lottieAnimationCompositionOwnerProvider = jVar5;
        this.lottieAnimationCacheWarmerProvider = jVar6;
        this.featureListAdapterProvider = jVar7;
    }

    public static sk0.b<MmdpLandingFragment> create(j<HeaderActions> jVar, j<ViewModelFactory<MmdpLandingViewModel>> jVar2, j<BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource>> jVar3, j<o> jVar4, j<MmdpLottieAnimationCompositionOwner> jVar5, j<MmdpLottieAnimationCacheWarmer> jVar6, j<com.disney.wdpro.commons.adapter.e<g>> jVar7) {
        return new MmdpLandingFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static void injectBannerFactory(MmdpLandingFragment mmdpLandingFragment, BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory) {
        mmdpLandingFragment.bannerFactory = bannerFactory;
    }

    public static void injectCrashHelper(MmdpLandingFragment mmdpLandingFragment, o oVar) {
        mmdpLandingFragment.crashHelper = oVar;
    }

    @Named(MmdpLandingFragmentModule.ADAPTER)
    public static void injectFeatureListAdapter(MmdpLandingFragment mmdpLandingFragment, com.disney.wdpro.commons.adapter.e<g> eVar) {
        mmdpLandingFragment.featureListAdapter = eVar;
    }

    public static void injectLottieAnimationCacheWarmer(MmdpLandingFragment mmdpLandingFragment, MmdpLottieAnimationCacheWarmer mmdpLottieAnimationCacheWarmer) {
        mmdpLandingFragment.lottieAnimationCacheWarmer = mmdpLottieAnimationCacheWarmer;
    }

    public static void injectLottieAnimationCompositionOwner(MmdpLandingFragment mmdpLandingFragment, MmdpLottieAnimationCompositionOwner mmdpLottieAnimationCompositionOwner) {
        mmdpLandingFragment.lottieAnimationCompositionOwner = mmdpLottieAnimationCompositionOwner;
    }

    public static void injectMmdpLandingViewModelFactory(MmdpLandingFragment mmdpLandingFragment, ViewModelFactory<MmdpLandingViewModel> viewModelFactory) {
        mmdpLandingFragment.mmdpLandingViewModelFactory = viewModelFactory;
    }

    public void injectMembers(MmdpLandingFragment mmdpLandingFragment) {
        MmdpBaseFragment_MembersInjector.injectBaseHeaderActions(mmdpLandingFragment, (HeaderActions) this.baseHeaderActionsProvider.get());
        injectMmdpLandingViewModelFactory(mmdpLandingFragment, (ViewModelFactory) this.mmdpLandingViewModelFactoryProvider.get());
        injectBannerFactory(mmdpLandingFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectCrashHelper(mmdpLandingFragment, (o) this.crashHelperProvider.get());
        injectLottieAnimationCompositionOwner(mmdpLandingFragment, (MmdpLottieAnimationCompositionOwner) this.lottieAnimationCompositionOwnerProvider.get());
        injectLottieAnimationCacheWarmer(mmdpLandingFragment, (MmdpLottieAnimationCacheWarmer) this.lottieAnimationCacheWarmerProvider.get());
        injectFeatureListAdapter(mmdpLandingFragment, (com.disney.wdpro.commons.adapter.e) this.featureListAdapterProvider.get());
    }
}
