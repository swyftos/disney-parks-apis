package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update;

import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class p implements sk0.b<o> {
    private final tk0.j<MAAccessibilityManager> accessibilityManagerProvider;
    private final tk0.j<MABannerFactory> bannerFactoryProvider;
    private final tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final tk0.j<MADrawableFactoryProvider> drawableFactoryProvider;
    private final tk0.j<MAHeaderHelper> headerHelperProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final tk0.j<MAViewModelFactory<t>> viewModelFactoryProvider;

    public static void a(o oVar, MAAccessibilityManager mAAccessibilityManager) {
        oVar.accessibilityManager = mAAccessibilityManager;
    }

    public static void b(o oVar, MABannerFactory mABannerFactory) {
        oVar.bannerFactory = mABannerFactory;
    }

    public static void c(o oVar, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        oVar.dimensionTransformer = mADimensionSpecTransformer;
    }

    public static void d(o oVar, MADrawableFactoryProvider mADrawableFactoryProvider) {
        oVar.drawableFactory = mADrawableFactoryProvider;
    }

    public static void e(o oVar, MAHeaderHelper mAHeaderHelper) {
        oVar.headerHelper = mAHeaderHelper;
    }

    public static void f(o oVar, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        oVar.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void g(o oVar, MAViewModelFactory<t> mAViewModelFactory) {
        oVar.viewModelFactory = mAViewModelFactory;
    }
}
