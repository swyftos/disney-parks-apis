package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import com.disney.wdpro.ma.detail.ui.common.ParkDestinationSpecificHandler;
import com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.detail.ui.detail.nav_outputs.MADetailNavigationOutputs;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation.MAEntitlementCancelScreenNavigator;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation.MARedeemScreenNavigator;
import com.disney.wdpro.ma.detail.ui.errors.MADetailsErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.detail.ui.errors.MADetailsErrors;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MANonStandardPassDetailsFragment_MembersInjector implements sk0.b<MANonStandardPassDetailsFragment> {
    private final tk0.j<BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final tk0.j<MAEntitlementCancelScreenNavigator> cancelScreenNavigatorProvider;
    private final tk0.j<MAImageLoader> imageLoaderProvider;
    private final tk0.j<MADetailNavigationOutputs> navigationOutputsProvider;
    private final tk0.j<ParkDestinationSpecificHandler> parkDestinationSpecificHandlerProvider;
    private final tk0.j<MAPeptasiaHexToPeptasiaIconMapper> peptasiaIconMapperProvider;
    private final tk0.j<MARedeemScreenNavigator> redeemScreenNavigatorProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final tk0.j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final tk0.j<MAViewModelFactory<MANonStandardPassDetailsViewModel>> viewModelFactoryProvider;

    private MANonStandardPassDetailsFragment_MembersInjector(tk0.j<MAViewModelFactory<MANonStandardPassDetailsViewModel>> jVar, tk0.j<MAImageLoader> jVar2, tk0.j<MAAssetTypeRendererFactory> jVar3, tk0.j<MAPeptasiaHexToPeptasiaIconMapper> jVar4, tk0.j<BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource>> jVar5, tk0.j<MADetailNavigationOutputs> jVar6, tk0.j<ScreenNavigationHelper> jVar7, tk0.j<ParkDestinationSpecificHandler> jVar8, tk0.j<MAEntitlementCancelScreenNavigator> jVar9, tk0.j<MARedeemScreenNavigator> jVar10) {
        this.viewModelFactoryProvider = jVar;
        this.imageLoaderProvider = jVar2;
        this.rendererFactoryProvider = jVar3;
        this.peptasiaIconMapperProvider = jVar4;
        this.bannerFactoryProvider = jVar5;
        this.navigationOutputsProvider = jVar6;
        this.screenNavigationHelperProvider = jVar7;
        this.parkDestinationSpecificHandlerProvider = jVar8;
        this.cancelScreenNavigatorProvider = jVar9;
        this.redeemScreenNavigatorProvider = jVar10;
    }

    public static sk0.b<MANonStandardPassDetailsFragment> create(tk0.j<MAViewModelFactory<MANonStandardPassDetailsViewModel>> jVar, tk0.j<MAImageLoader> jVar2, tk0.j<MAAssetTypeRendererFactory> jVar3, tk0.j<MAPeptasiaHexToPeptasiaIconMapper> jVar4, tk0.j<BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource>> jVar5, tk0.j<MADetailNavigationOutputs> jVar6, tk0.j<ScreenNavigationHelper> jVar7, tk0.j<ParkDestinationSpecificHandler> jVar8, tk0.j<MAEntitlementCancelScreenNavigator> jVar9, tk0.j<MARedeemScreenNavigator> jVar10) {
        return new MANonStandardPassDetailsFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectBannerFactory(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment, BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> bannerFactory) {
        mANonStandardPassDetailsFragment.bannerFactory = bannerFactory;
    }

    public static void injectCancelScreenNavigator(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment, MAEntitlementCancelScreenNavigator mAEntitlementCancelScreenNavigator) {
        mANonStandardPassDetailsFragment.cancelScreenNavigator = mAEntitlementCancelScreenNavigator;
    }

    public static void injectImageLoader(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment, MAImageLoader mAImageLoader) {
        mANonStandardPassDetailsFragment.imageLoader = mAImageLoader;
    }

    public static void injectNavigationOutputs(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment, MADetailNavigationOutputs mADetailNavigationOutputs) {
        mANonStandardPassDetailsFragment.navigationOutputs = mADetailNavigationOutputs;
    }

    public static void injectParkDestinationSpecificHandler(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment, ParkDestinationSpecificHandler parkDestinationSpecificHandler) {
        mANonStandardPassDetailsFragment.parkDestinationSpecificHandler = parkDestinationSpecificHandler;
    }

    public static void injectPeptasiaIconMapper(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment, MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        mANonStandardPassDetailsFragment.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public static void injectRedeemScreenNavigator(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment, MARedeemScreenNavigator mARedeemScreenNavigator) {
        mANonStandardPassDetailsFragment.redeemScreenNavigator = mARedeemScreenNavigator;
    }

    public static void injectRendererFactory(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        mANonStandardPassDetailsFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectScreenNavigationHelper(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment, ScreenNavigationHelper screenNavigationHelper) {
        mANonStandardPassDetailsFragment.screenNavigationHelper = screenNavigationHelper;
    }

    public static void injectViewModelFactory(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment, MAViewModelFactory<MANonStandardPassDetailsViewModel> mAViewModelFactory) {
        mANonStandardPassDetailsFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment) {
        injectViewModelFactory(mANonStandardPassDetailsFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectImageLoader(mANonStandardPassDetailsFragment, (MAImageLoader) this.imageLoaderProvider.get());
        injectRendererFactory(mANonStandardPassDetailsFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        injectPeptasiaIconMapper(mANonStandardPassDetailsFragment, (MAPeptasiaHexToPeptasiaIconMapper) this.peptasiaIconMapperProvider.get());
        injectBannerFactory(mANonStandardPassDetailsFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectNavigationOutputs(mANonStandardPassDetailsFragment, (MADetailNavigationOutputs) this.navigationOutputsProvider.get());
        injectScreenNavigationHelper(mANonStandardPassDetailsFragment, (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
        injectParkDestinationSpecificHandler(mANonStandardPassDetailsFragment, (ParkDestinationSpecificHandler) this.parkDestinationSpecificHandlerProvider.get());
        injectCancelScreenNavigator(mANonStandardPassDetailsFragment, (MAEntitlementCancelScreenNavigator) this.cancelScreenNavigatorProvider.get());
        injectRedeemScreenNavigator(mANonStandardPassDetailsFragment, (MARedeemScreenNavigator) this.redeemScreenNavigatorProvider.get());
    }
}
