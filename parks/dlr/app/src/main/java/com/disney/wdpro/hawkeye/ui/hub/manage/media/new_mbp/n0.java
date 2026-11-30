package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp;

import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class n0 implements sk0.b<m0> {
    private final tk0.j<MAAccessibilityManager> accessibilityManagerProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a> adapterProvider;
    private final tk0.j<MABannerFactory> bannerFactoryProvider;
    private final tk0.j<MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f>> bluetoothRowViewModelFactoryProvider;
    private final tk0.j<MAViewModelFactory<v0>> carouselViewModelFactoryProvider;
    private final tk0.j<MAViewModelFactory<d>> detailsViewModelFactoryProvider;
    private final tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final tk0.j<MAHeaderHelper> headerHelperProvider;
    private final tk0.j<MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i>> lightUpThemeRowViewModelFactoryProvider;
    private final tk0.j<ou.a<MALoaderLayout.Config>> loaderConfigurationProvider;
    private final tk0.j<MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o>> mediaSecondaryStatusRowViewModelFactoryProvider;
    private final tk0.j<MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u>> mediaStatusRowViewModelFactoryProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.common.c> pageTransformerFactoryProvider;
    private final tk0.j<qu.e.a> permissionsInvokerInputProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final tk0.j<MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x>> settingsRowViewModelFactoryProvider;
    private final tk0.j<MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0>> updateRowViewModelFactoryProvider;

    public static void a(m0 m0Var, MAAccessibilityManager mAAccessibilityManager) {
        m0Var.accessibilityManager = mAAccessibilityManager;
    }

    public static void b(m0 m0Var, com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a aVar) {
        m0Var.adapter = aVar;
    }

    public static void c(m0 m0Var, MABannerFactory mABannerFactory) {
        m0Var.bannerFactory = mABannerFactory;
    }

    public static void d(m0 m0Var, MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f> mAViewModelFactory) {
        m0Var.bluetoothRowViewModelFactory = mAViewModelFactory;
    }

    public static void e(m0 m0Var, MAViewModelFactory<v0> mAViewModelFactory) {
        m0Var.carouselViewModelFactory = mAViewModelFactory;
    }

    public static void f(m0 m0Var, MAViewModelFactory<d> mAViewModelFactory) {
        m0Var.detailsViewModelFactory = mAViewModelFactory;
    }

    public static void g(m0 m0Var, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        m0Var.dimensionTransformer = mADimensionSpecTransformer;
    }

    public static void h(m0 m0Var, MAHeaderHelper mAHeaderHelper) {
        m0Var.headerHelper = mAHeaderHelper;
    }

    public static void i(m0 m0Var, MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i> mAViewModelFactory) {
        m0Var.lightUpThemeRowViewModelFactory = mAViewModelFactory;
    }

    public static void j(m0 m0Var, ou.a<MALoaderLayout.Config> aVar) {
        m0Var.loaderConfigurationProvider = aVar;
    }

    public static void k(m0 m0Var, MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o> mAViewModelFactory) {
        m0Var.mediaSecondaryStatusRowViewModelFactory = mAViewModelFactory;
    }

    public static void l(m0 m0Var, MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u> mAViewModelFactory) {
        m0Var.mediaStatusRowViewModelFactory = mAViewModelFactory;
    }

    public static void m(m0 m0Var, com.disney.wdpro.hawkeye.ui.common.c cVar) {
        m0Var.pageTransformerFactory = cVar;
    }

    public static void n(m0 m0Var, qu.e.a aVar) {
        m0Var.permissionsInvokerInput = aVar;
    }

    public static void o(m0 m0Var, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        m0Var.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void p(m0 m0Var, MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x> mAViewModelFactory) {
        m0Var.settingsRowViewModelFactory = mAViewModelFactory;
    }

    public static void q(m0 m0Var, MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0> mAViewModelFactory) {
        m0Var.updateRowViewModelFactory = mAViewModelFactory;
    }
}
