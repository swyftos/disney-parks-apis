package com.disney.wdpro.ma.detail.ui.detail.standard;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.detail.ui.common.ParkDestinationSpecificHandler;
import com.disney.wdpro.ma.detail.ui.detail.nav_outputs.MADetailNavigationOutputs;
import com.disney.wdpro.ma.detail.ui.errors.MADetailsErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.detail.ui.errors.MADetailsErrors;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MAStandardParkPassDetailsFragment_MembersInjector implements sk0.b<MAStandardParkPassDetailsFragment> {
    private final j<BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MAImageLoader> imageLoaderProvider;
    private final j<MADetailNavigationOutputs> navigationOutputsProvider;
    private final j<ParkDestinationSpecificHandler> parkDestinationSpecificHandlerProvider;
    private final j<MAPeptasiaHexToPeptasiaIconMapper> peptasiaIconMapperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAViewModelFactory<MAStandardParkPassDetailsViewModel>> viewModelFactoryProvider;

    private MAStandardParkPassDetailsFragment_MembersInjector(j<MAViewModelFactory<MAStandardParkPassDetailsViewModel>> jVar, j<MAImageLoader> jVar2, j<MAAssetTypeRendererFactory> jVar3, j<MAPeptasiaHexToPeptasiaIconMapper> jVar4, j<MADetailNavigationOutputs> jVar5, j<BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource>> jVar6, j<o> jVar7, j<ParkDestinationSpecificHandler> jVar8) {
        this.viewModelFactoryProvider = jVar;
        this.imageLoaderProvider = jVar2;
        this.rendererFactoryProvider = jVar3;
        this.peptasiaIconMapperProvider = jVar4;
        this.navigationOutputsProvider = jVar5;
        this.bannerFactoryProvider = jVar6;
        this.crashHelperProvider = jVar7;
        this.parkDestinationSpecificHandlerProvider = jVar8;
    }

    public static sk0.b<MAStandardParkPassDetailsFragment> create(j<MAViewModelFactory<MAStandardParkPassDetailsViewModel>> jVar, j<MAImageLoader> jVar2, j<MAAssetTypeRendererFactory> jVar3, j<MAPeptasiaHexToPeptasiaIconMapper> jVar4, j<MADetailNavigationOutputs> jVar5, j<BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource>> jVar6, j<o> jVar7, j<ParkDestinationSpecificHandler> jVar8) {
        return new MAStandardParkPassDetailsFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static void injectBannerFactory(MAStandardParkPassDetailsFragment mAStandardParkPassDetailsFragment, BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> bannerFactory) {
        mAStandardParkPassDetailsFragment.bannerFactory = bannerFactory;
    }

    public static void injectCrashHelper(MAStandardParkPassDetailsFragment mAStandardParkPassDetailsFragment, o oVar) {
        mAStandardParkPassDetailsFragment.crashHelper = oVar;
    }

    public static void injectImageLoader(MAStandardParkPassDetailsFragment mAStandardParkPassDetailsFragment, MAImageLoader mAImageLoader) {
        mAStandardParkPassDetailsFragment.imageLoader = mAImageLoader;
    }

    public static void injectNavigationOutputs(MAStandardParkPassDetailsFragment mAStandardParkPassDetailsFragment, MADetailNavigationOutputs mADetailNavigationOutputs) {
        mAStandardParkPassDetailsFragment.navigationOutputs = mADetailNavigationOutputs;
    }

    public static void injectParkDestinationSpecificHandler(MAStandardParkPassDetailsFragment mAStandardParkPassDetailsFragment, ParkDestinationSpecificHandler parkDestinationSpecificHandler) {
        mAStandardParkPassDetailsFragment.parkDestinationSpecificHandler = parkDestinationSpecificHandler;
    }

    public static void injectPeptasiaIconMapper(MAStandardParkPassDetailsFragment mAStandardParkPassDetailsFragment, MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        mAStandardParkPassDetailsFragment.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public static void injectRendererFactory(MAStandardParkPassDetailsFragment mAStandardParkPassDetailsFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        mAStandardParkPassDetailsFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectViewModelFactory(MAStandardParkPassDetailsFragment mAStandardParkPassDetailsFragment, MAViewModelFactory<MAStandardParkPassDetailsViewModel> mAViewModelFactory) {
        mAStandardParkPassDetailsFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(MAStandardParkPassDetailsFragment mAStandardParkPassDetailsFragment) {
        injectViewModelFactory(mAStandardParkPassDetailsFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectImageLoader(mAStandardParkPassDetailsFragment, (MAImageLoader) this.imageLoaderProvider.get());
        injectRendererFactory(mAStandardParkPassDetailsFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        injectPeptasiaIconMapper(mAStandardParkPassDetailsFragment, (MAPeptasiaHexToPeptasiaIconMapper) this.peptasiaIconMapperProvider.get());
        injectNavigationOutputs(mAStandardParkPassDetailsFragment, (MADetailNavigationOutputs) this.navigationOutputsProvider.get());
        injectBannerFactory(mAStandardParkPassDetailsFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectCrashHelper(mAStandardParkPassDetailsFragment, (o) this.crashHelperProvider.get());
        injectParkDestinationSpecificHandler(mAStandardParkPassDetailsFragment, (ParkDestinationSpecificHandler) this.parkDestinationSpecificHandlerProvider.get());
    }
}
