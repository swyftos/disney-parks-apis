package com.disney.wdpro.ma.orion.ui.routing.purchase.individual;

import com.disney.wdpro.analytics.o;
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
public final class OrionIndividualRoutingFragment_MembersInjector implements sk0.b<OrionIndividualRoutingFragment> {
    private final j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MADefaultImageLoader> imageLoaderProvider;
    private final j<MAHeaderHelper> navHeaderHelperProvider;
    private final j<MAPeptasiaHexToPeptasiaIconMapper> peptasiaIconMapperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAHeaderHelper> snowballHeaderProvider;
    private final j<MAViewModelFactory<OrionIndividualRoutingViewModel>> viewModelFactoryProvider;

    private OrionIndividualRoutingFragment_MembersInjector(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionIndividualRoutingViewModel>> jVar5, j<MADefaultImageLoader> jVar6, j<MAPeptasiaHexToPeptasiaIconMapper> jVar7, j<MAHeaderHelper> jVar8) {
        this.rendererFactoryProvider = jVar;
        this.navHeaderHelperProvider = jVar2;
        this.bannerFactoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.imageLoaderProvider = jVar6;
        this.peptasiaIconMapperProvider = jVar7;
        this.snowballHeaderProvider = jVar8;
    }

    public static sk0.b<OrionIndividualRoutingFragment> create(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionIndividualRoutingViewModel>> jVar5, j<MADefaultImageLoader> jVar6, j<MAPeptasiaHexToPeptasiaIconMapper> jVar7, j<MAHeaderHelper> jVar8) {
        return new OrionIndividualRoutingFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static void injectImageLoader(OrionIndividualRoutingFragment orionIndividualRoutingFragment, MADefaultImageLoader mADefaultImageLoader) {
        orionIndividualRoutingFragment.imageLoader = mADefaultImageLoader;
    }

    public static void injectPeptasiaIconMapper(OrionIndividualRoutingFragment orionIndividualRoutingFragment, MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        orionIndividualRoutingFragment.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public static void injectSnowballHeader(OrionIndividualRoutingFragment orionIndividualRoutingFragment, MAHeaderHelper mAHeaderHelper) {
        orionIndividualRoutingFragment.snowballHeader = mAHeaderHelper;
    }

    public static void injectViewModelFactory(OrionIndividualRoutingFragment orionIndividualRoutingFragment, MAViewModelFactory<OrionIndividualRoutingViewModel> mAViewModelFactory) {
        orionIndividualRoutingFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionIndividualRoutingFragment orionIndividualRoutingFragment) {
        OrionFragment_MembersInjector.injectRendererFactory(orionIndividualRoutingFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        OrionFragment_MembersInjector.injectNavHeaderHelper(orionIndividualRoutingFragment, (MAHeaderHelper) this.navHeaderHelperProvider.get());
        OrionFragment_MembersInjector.injectBannerFactory(orionIndividualRoutingFragment, (BannerFactory) this.bannerFactoryProvider.get());
        OrionFragment_MembersInjector.injectCrashHelper(orionIndividualRoutingFragment, (o) this.crashHelperProvider.get());
        injectViewModelFactory(orionIndividualRoutingFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectImageLoader(orionIndividualRoutingFragment, (MADefaultImageLoader) this.imageLoaderProvider.get());
        injectPeptasiaIconMapper(orionIndividualRoutingFragment, (MAPeptasiaHexToPeptasiaIconMapper) this.peptasiaIconMapperProvider.get());
        injectSnowballHeader(orionIndividualRoutingFragment, (MAHeaderHelper) this.snowballHeaderProvider.get());
    }
}
