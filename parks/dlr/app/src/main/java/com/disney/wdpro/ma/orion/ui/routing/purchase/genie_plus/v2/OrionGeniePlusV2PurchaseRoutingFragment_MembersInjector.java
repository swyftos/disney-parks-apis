package com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.common.debug.SomethingWentWrongDebugHelper;
import com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment_MembersInjector;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.OrionGenieIntroAnalyticsHelper;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseRoutingFragment_MembersInjector implements sk0.b<OrionGeniePlusV2PurchaseRoutingFragment> {
    private final j<OrionGenieIntroAnalyticsHelper> analyticsHelperProvider;
    private final j<MAAssetTypeRendererFactory> assetRendererFactoryProvider;
    private final j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MADefaultImageLoader> imageLoaderProvider;
    private final j<MAHeaderHelper> navHeaderHelperProvider;
    private final j<MAPeptasiaHexToPeptasiaIconMapper> peptasiaIconMapperProvider;
    private final j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> pixelDimensionTransformerProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAHeaderHelper> snowballHeaderProvider;
    private final j<SomethingWentWrongDebugHelper> somethingWentWrongDebugHelperProvider;
    private final j<MAViewModelFactory<OrionGeniePlusV2PurchaseRoutingViewModel>> viewModelFactoryProvider;

    private OrionGeniePlusV2PurchaseRoutingFragment_MembersInjector(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionGeniePlusV2PurchaseRoutingViewModel>> jVar5, j<MADefaultImageLoader> jVar6, j<MAPeptasiaHexToPeptasiaIconMapper> jVar7, j<MAHeaderHelper> jVar8, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar9, j<MAAssetTypeRendererFactory> jVar10, j<SomethingWentWrongDebugHelper> jVar11, j<OrionGenieIntroAnalyticsHelper> jVar12) {
        this.rendererFactoryProvider = jVar;
        this.navHeaderHelperProvider = jVar2;
        this.bannerFactoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.imageLoaderProvider = jVar6;
        this.peptasiaIconMapperProvider = jVar7;
        this.snowballHeaderProvider = jVar8;
        this.pixelDimensionTransformerProvider = jVar9;
        this.assetRendererFactoryProvider = jVar10;
        this.somethingWentWrongDebugHelperProvider = jVar11;
        this.analyticsHelperProvider = jVar12;
    }

    public static sk0.b<OrionGeniePlusV2PurchaseRoutingFragment> create(j<MAAssetTypeRendererFactory> jVar, j<MAHeaderHelper> jVar2, j<BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource>> jVar3, j<o> jVar4, j<MAViewModelFactory<OrionGeniePlusV2PurchaseRoutingViewModel>> jVar5, j<MADefaultImageLoader> jVar6, j<MAPeptasiaHexToPeptasiaIconMapper> jVar7, j<MAHeaderHelper> jVar8, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar9, j<MAAssetTypeRendererFactory> jVar10, j<SomethingWentWrongDebugHelper> jVar11, j<OrionGenieIntroAnalyticsHelper> jVar12) {
        return new OrionGeniePlusV2PurchaseRoutingFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectAnalyticsHelper(OrionGeniePlusV2PurchaseRoutingFragment orionGeniePlusV2PurchaseRoutingFragment, OrionGenieIntroAnalyticsHelper orionGenieIntroAnalyticsHelper) {
        orionGeniePlusV2PurchaseRoutingFragment.analyticsHelper = orionGenieIntroAnalyticsHelper;
    }

    public static void injectAssetRendererFactory(OrionGeniePlusV2PurchaseRoutingFragment orionGeniePlusV2PurchaseRoutingFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        orionGeniePlusV2PurchaseRoutingFragment.assetRendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectImageLoader(OrionGeniePlusV2PurchaseRoutingFragment orionGeniePlusV2PurchaseRoutingFragment, MADefaultImageLoader mADefaultImageLoader) {
        orionGeniePlusV2PurchaseRoutingFragment.imageLoader = mADefaultImageLoader;
    }

    public static void injectPeptasiaIconMapper(OrionGeniePlusV2PurchaseRoutingFragment orionGeniePlusV2PurchaseRoutingFragment, MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        orionGeniePlusV2PurchaseRoutingFragment.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public static void injectPixelDimensionTransformer(OrionGeniePlusV2PurchaseRoutingFragment orionGeniePlusV2PurchaseRoutingFragment, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        orionGeniePlusV2PurchaseRoutingFragment.pixelDimensionTransformer = mADimensionSpecTransformer;
    }

    public static void injectSnowballHeader(OrionGeniePlusV2PurchaseRoutingFragment orionGeniePlusV2PurchaseRoutingFragment, MAHeaderHelper mAHeaderHelper) {
        orionGeniePlusV2PurchaseRoutingFragment.snowballHeader = mAHeaderHelper;
    }

    public static void injectSomethingWentWrongDebugHelper(OrionGeniePlusV2PurchaseRoutingFragment orionGeniePlusV2PurchaseRoutingFragment, SomethingWentWrongDebugHelper somethingWentWrongDebugHelper) {
        orionGeniePlusV2PurchaseRoutingFragment.somethingWentWrongDebugHelper = somethingWentWrongDebugHelper;
    }

    public static void injectViewModelFactory(OrionGeniePlusV2PurchaseRoutingFragment orionGeniePlusV2PurchaseRoutingFragment, MAViewModelFactory<OrionGeniePlusV2PurchaseRoutingViewModel> mAViewModelFactory) {
        orionGeniePlusV2PurchaseRoutingFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionGeniePlusV2PurchaseRoutingFragment orionGeniePlusV2PurchaseRoutingFragment) {
        OrionFragment_MembersInjector.injectRendererFactory(orionGeniePlusV2PurchaseRoutingFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        OrionFragment_MembersInjector.injectNavHeaderHelper(orionGeniePlusV2PurchaseRoutingFragment, (MAHeaderHelper) this.navHeaderHelperProvider.get());
        OrionFragment_MembersInjector.injectBannerFactory(orionGeniePlusV2PurchaseRoutingFragment, (BannerFactory) this.bannerFactoryProvider.get());
        OrionFragment_MembersInjector.injectCrashHelper(orionGeniePlusV2PurchaseRoutingFragment, (o) this.crashHelperProvider.get());
        injectViewModelFactory(orionGeniePlusV2PurchaseRoutingFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectImageLoader(orionGeniePlusV2PurchaseRoutingFragment, (MADefaultImageLoader) this.imageLoaderProvider.get());
        injectPeptasiaIconMapper(orionGeniePlusV2PurchaseRoutingFragment, (MAPeptasiaHexToPeptasiaIconMapper) this.peptasiaIconMapperProvider.get());
        injectSnowballHeader(orionGeniePlusV2PurchaseRoutingFragment, (MAHeaderHelper) this.snowballHeaderProvider.get());
        injectPixelDimensionTransformer(orionGeniePlusV2PurchaseRoutingFragment, (MADimensionSpecTransformer) this.pixelDimensionTransformerProvider.get());
        injectAssetRendererFactory(orionGeniePlusV2PurchaseRoutingFragment, (MAAssetTypeRendererFactory) this.assetRendererFactoryProvider.get());
        injectSomethingWentWrongDebugHelper(orionGeniePlusV2PurchaseRoutingFragment, (SomethingWentWrongDebugHelper) this.somethingWentWrongDebugHelperProvider.get());
        injectAnalyticsHelper(orionGeniePlusV2PurchaseRoutingFragment, (OrionGenieIntroAnalyticsHelper) this.analyticsHelperProvider.get());
    }
}
