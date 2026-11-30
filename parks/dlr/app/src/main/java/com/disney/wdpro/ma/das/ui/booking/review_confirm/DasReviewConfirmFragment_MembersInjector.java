package com.disney.wdpro.ma.das.ui.booking.review_confirm;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.das.ui.common.navigation.DasScreenNavigationHelper;
import com.disney.wdpro.ma.das.ui.common.ui.DasFragment_MembersInjector;
import com.disney.wdpro.ma.das.ui.common.ui.DasHeaderIconDisplayHandler;
import com.disney.wdpro.ma.das.ui.errors.DasErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import dagger.android.f;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasReviewConfirmFragment_MembersInjector implements sk0.b<DasReviewConfirmFragment> {
    private final j<f<Object>> androidInjectorProvider;
    private final j<MAAssetTypeRendererFactory> assetRendererFactoryProvider;
    private final j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> bannerFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<DasDestination> dasDestinationProvider;
    private final j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionSpecToPixelTransformerProvider;
    private final j<DasHeaderIconDisplayHandler> headerIconDisplayHandlerProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<DasScreenNavigationHelper> screenNavigationHelperProvider;
    private final j<MAHeaderHelper> snowballHeaderHelperProvider;
    private final j<MAViewModelFactory<DasReviewConfirmViewModel>> viewModelFactoryProvider;

    private DasReviewConfirmFragment_MembersInjector(j<f<Object>> jVar, j<MAAssetTypeRendererFactory> jVar2, j<MAHeaderHelper> jVar3, j<o> jVar4, j<MAViewModelFactory<DasReviewConfirmViewModel>> jVar5, j<MAAssetTypeRendererFactory> jVar6, j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> jVar7, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar8, j<DasScreenNavigationHelper> jVar9, j<DasDestination> jVar10, j<DasHeaderIconDisplayHandler> jVar11) {
        this.androidInjectorProvider = jVar;
        this.rendererFactoryProvider = jVar2;
        this.snowballHeaderHelperProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.assetRendererFactoryProvider = jVar6;
        this.bannerFactoryProvider = jVar7;
        this.dimensionSpecToPixelTransformerProvider = jVar8;
        this.screenNavigationHelperProvider = jVar9;
        this.dasDestinationProvider = jVar10;
        this.headerIconDisplayHandlerProvider = jVar11;
    }

    public static sk0.b<DasReviewConfirmFragment> create(j<f<Object>> jVar, j<MAAssetTypeRendererFactory> jVar2, j<MAHeaderHelper> jVar3, j<o> jVar4, j<MAViewModelFactory<DasReviewConfirmViewModel>> jVar5, j<MAAssetTypeRendererFactory> jVar6, j<BannerFactory<DasErrors, DasErrorBannerMsgsDataSource>> jVar7, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar8, j<DasScreenNavigationHelper> jVar9, j<DasDestination> jVar10, j<DasHeaderIconDisplayHandler> jVar11) {
        return new DasReviewConfirmFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectAssetRendererFactory(DasReviewConfirmFragment dasReviewConfirmFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        dasReviewConfirmFragment.assetRendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectBannerFactory(DasReviewConfirmFragment dasReviewConfirmFragment, BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory) {
        dasReviewConfirmFragment.bannerFactory = bannerFactory;
    }

    public static void injectDasDestination(DasReviewConfirmFragment dasReviewConfirmFragment, DasDestination dasDestination) {
        dasReviewConfirmFragment.dasDestination = dasDestination;
    }

    public static void injectDimensionSpecToPixelTransformer(DasReviewConfirmFragment dasReviewConfirmFragment, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        dasReviewConfirmFragment.dimensionSpecToPixelTransformer = mADimensionSpecTransformer;
    }

    public static void injectHeaderIconDisplayHandler(DasReviewConfirmFragment dasReviewConfirmFragment, DasHeaderIconDisplayHandler dasHeaderIconDisplayHandler) {
        dasReviewConfirmFragment.headerIconDisplayHandler = dasHeaderIconDisplayHandler;
    }

    public static void injectScreenNavigationHelper(DasReviewConfirmFragment dasReviewConfirmFragment, DasScreenNavigationHelper dasScreenNavigationHelper) {
        dasReviewConfirmFragment.screenNavigationHelper = dasScreenNavigationHelper;
    }

    public static void injectViewModelFactory(DasReviewConfirmFragment dasReviewConfirmFragment, MAViewModelFactory<DasReviewConfirmViewModel> mAViewModelFactory) {
        dasReviewConfirmFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(DasReviewConfirmFragment dasReviewConfirmFragment) {
        dagger.android.support.d.a(dasReviewConfirmFragment, (f) this.androidInjectorProvider.get());
        DasFragment_MembersInjector.injectRendererFactory(dasReviewConfirmFragment, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
        DasFragment_MembersInjector.injectSnowballHeaderHelper(dasReviewConfirmFragment, (MAHeaderHelper) this.snowballHeaderHelperProvider.get());
        DasFragment_MembersInjector.injectCrashHelper(dasReviewConfirmFragment, (o) this.crashHelperProvider.get());
        injectViewModelFactory(dasReviewConfirmFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectAssetRendererFactory(dasReviewConfirmFragment, (MAAssetTypeRendererFactory) this.assetRendererFactoryProvider.get());
        injectBannerFactory(dasReviewConfirmFragment, (BannerFactory) this.bannerFactoryProvider.get());
        injectDimensionSpecToPixelTransformer(dasReviewConfirmFragment, (MADimensionSpecTransformer) this.dimensionSpecToPixelTransformerProvider.get());
        injectScreenNavigationHelper(dasReviewConfirmFragment, (DasScreenNavigationHelper) this.screenNavigationHelperProvider.get());
        injectDasDestination(dasReviewConfirmFragment, (DasDestination) this.dasDestinationProvider.get());
        injectHeaderIconDisplayHandler(dasReviewConfirmFragment, (DasHeaderIconDisplayHandler) this.headerIconDisplayHandlerProvider.get());
    }
}
