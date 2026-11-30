package com.disney.wdpro.ma.orion.ui.routing.flex.booking;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.common.debug.SomethingWentWrongDebugHelper;
import com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment_MembersInjector;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexBookingRoutingFragment_MembersInjector implements sk0.b<OrionFlexBookingRoutingFragment> {
    private final j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MADefaultImageLoader> imageLoaderProvider;
    private final j<MAHeaderHelper> navHeaderHelperProvider;
    private final j<MAPeptasiaHexToPeptasiaIconMapper> peptasiaIconMapperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAHeaderHelper> snowballHeaderProvider;
    private final j<SomethingWentWrongDebugHelper> somethingWentWrongDebugHelperProvider;
    private final j<MAViewModelFactory<OrionFlexBookingRoutingViewModel>> viewModelFactoryProvider;

    private OrionFlexBookingRoutingFragment_MembersInjector(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionFlexBookingRoutingViewModel>> jVar5, j<MADefaultImageLoader> jVar6, j<MAPeptasiaHexToPeptasiaIconMapper> jVar7, j<MAHeaderHelper> jVar8, j<SomethingWentWrongDebugHelper> jVar9) {
        this.rendererFactoryProvider = jVar;
        this.navHeaderHelperProvider = jVar2;
        this.bannerFactoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.imageLoaderProvider = jVar6;
        this.peptasiaIconMapperProvider = jVar7;
        this.snowballHeaderProvider = jVar8;
        this.somethingWentWrongDebugHelperProvider = jVar9;
    }

    public static sk0.b<OrionFlexBookingRoutingFragment> create(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionFlexBookingRoutingViewModel>> jVar5, j<MADefaultImageLoader> jVar6, j<MAPeptasiaHexToPeptasiaIconMapper> jVar7, j<MAHeaderHelper> jVar8, j<SomethingWentWrongDebugHelper> jVar9) {
        return new OrionFlexBookingRoutingFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectImageLoader(OrionFlexBookingRoutingFragment orionFlexBookingRoutingFragment, MADefaultImageLoader mADefaultImageLoader) {
        orionFlexBookingRoutingFragment.imageLoader = mADefaultImageLoader;
    }

    public static void injectPeptasiaIconMapper(OrionFlexBookingRoutingFragment orionFlexBookingRoutingFragment, MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        orionFlexBookingRoutingFragment.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public static void injectSnowballHeader(OrionFlexBookingRoutingFragment orionFlexBookingRoutingFragment, MAHeaderHelper mAHeaderHelper) {
        orionFlexBookingRoutingFragment.snowballHeader = mAHeaderHelper;
    }

    public static void injectSomethingWentWrongDebugHelper(OrionFlexBookingRoutingFragment orionFlexBookingRoutingFragment, SomethingWentWrongDebugHelper somethingWentWrongDebugHelper) {
        orionFlexBookingRoutingFragment.somethingWentWrongDebugHelper = somethingWentWrongDebugHelper;
    }

    public static void injectViewModelFactory(OrionFlexBookingRoutingFragment orionFlexBookingRoutingFragment, MAViewModelFactory<OrionFlexBookingRoutingViewModel> mAViewModelFactory) {
        orionFlexBookingRoutingFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionFlexBookingRoutingFragment orionFlexBookingRoutingFragment) {
        OrionFragment_MembersInjector.injectRendererFactory(orionFlexBookingRoutingFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        OrionFragment_MembersInjector.injectNavHeaderHelper(orionFlexBookingRoutingFragment, (MAHeaderHelper) this.navHeaderHelperProvider.get());
        OrionFragment_MembersInjector.injectBannerFactory(orionFlexBookingRoutingFragment, (BannerFactory) this.bannerFactoryProvider.get());
        OrionFragment_MembersInjector.injectCrashHelper(orionFlexBookingRoutingFragment, (o) this.crashHelperProvider.get());
        injectViewModelFactory(orionFlexBookingRoutingFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectImageLoader(orionFlexBookingRoutingFragment, (MADefaultImageLoader) this.imageLoaderProvider.get());
        injectPeptasiaIconMapper(orionFlexBookingRoutingFragment, (MAPeptasiaHexToPeptasiaIconMapper) this.peptasiaIconMapperProvider.get());
        injectSnowballHeader(orionFlexBookingRoutingFragment, (MAHeaderHelper) this.snowballHeaderProvider.get());
        injectSomethingWentWrongDebugHelper(orionFlexBookingRoutingFragment, (SomethingWentWrongDebugHelper) this.somethingWentWrongDebugHelperProvider.get());
    }
}
