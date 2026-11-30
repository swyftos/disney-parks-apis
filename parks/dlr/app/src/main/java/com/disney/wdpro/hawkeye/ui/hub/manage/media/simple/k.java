package com.disney.wdpro.hawkeye.ui.hub.manage.media.simple;

import com.disney.wdpro.hawkeye.ui.hub.manage.media.HawkeyePageTransformerConfiguration;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class k implements sk0.b<HawkeyeManageSimpleMediaFragment> {
    private final tk0.j<MAAccessibilityManager> accessibilityManagerProvider;
    private final tk0.j<androidx.recyclerview.widget.r<vw.a, ?>> adapterProvider;
    private final tk0.j<MABannerFactory> bannerFactoryProvider;
    private final tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final tk0.j<ou.a<MALoaderLayout.Config>> loaderConfigurationProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.l> manageUiModelToManageDetailSectionAdapterProvider;
    private final tk0.j<HawkeyePageTransformerConfiguration> pageTransformerConfigurationProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.common.c> pageTransformerFactoryProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final tk0.j<MAViewModelFactory<m>> viewModelFactoryProvider;

    public static void a(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment, MAAccessibilityManager mAAccessibilityManager) {
        hawkeyeManageSimpleMediaFragment.accessibilityManager = mAAccessibilityManager;
    }

    public static void b(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment, androidx.recyclerview.widget.r<vw.a, ?> rVar) {
        hawkeyeManageSimpleMediaFragment.adapter = rVar;
    }

    public static void c(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment, MABannerFactory mABannerFactory) {
        hawkeyeManageSimpleMediaFragment.bannerFactory = mABannerFactory;
    }

    public static void d(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        hawkeyeManageSimpleMediaFragment.dimensionTransformer = mADimensionSpecTransformer;
    }

    public static void e(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment, ou.a<MALoaderLayout.Config> aVar) {
        hawkeyeManageSimpleMediaFragment.loaderConfigurationProvider = aVar;
    }

    public static void f(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment, com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.l lVar) {
        hawkeyeManageSimpleMediaFragment.manageUiModelToManageDetailSectionAdapter = lVar;
    }

    public static void g(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment, HawkeyePageTransformerConfiguration hawkeyePageTransformerConfiguration) {
        hawkeyeManageSimpleMediaFragment.pageTransformerConfiguration = hawkeyePageTransformerConfiguration;
    }

    public static void h(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment, com.disney.wdpro.hawkeye.ui.common.c cVar) {
        hawkeyeManageSimpleMediaFragment.pageTransformerFactory = cVar;
    }

    public static void i(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        hawkeyeManageSimpleMediaFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void j(HawkeyeManageSimpleMediaFragment hawkeyeManageSimpleMediaFragment, MAViewModelFactory<m> mAViewModelFactory) {
        hawkeyeManageSimpleMediaFragment.viewModelFactory = mAViewModelFactory;
    }
}
