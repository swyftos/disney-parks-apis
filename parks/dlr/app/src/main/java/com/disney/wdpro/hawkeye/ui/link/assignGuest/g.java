package com.disney.wdpro.hawkeye.ui.link.assignGuest;

import android.view.accessibility.AccessibilityManager;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements sk0.b<f> {
    private final tk0.j<AccessibilityManager> accessibilityManagerProvider;
    private final tk0.j<MABannerFactory> bannerFactoryProvider;
    private final tk0.j<MACrossFadeAnimator> crossFadeAnimatorProvider;
    private final tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final tk0.j<MAHeaderHelper> headerHelperProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final tk0.j<MAAssetTypeRendererFactory> renderersFactoryProvider;
    private final tk0.j<MAViewModelFactory<i>> viewModelFactoryProvider;

    public static void a(f fVar, AccessibilityManager accessibilityManager) {
        fVar.accessibilityManager = accessibilityManager;
    }

    public static void b(f fVar, MABannerFactory mABannerFactory) {
        fVar.bannerFactory = mABannerFactory;
    }

    public static void c(f fVar, MACrossFadeAnimator mACrossFadeAnimator) {
        fVar.crossFadeAnimator = mACrossFadeAnimator;
    }

    public static void d(f fVar, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        fVar.dimensionTransformer = mADimensionSpecTransformer;
    }

    public static void e(f fVar, MAHeaderHelper mAHeaderHelper) {
        fVar.headerHelper = mAHeaderHelper;
    }

    public static void f(f fVar, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        fVar.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void g(f fVar, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        fVar.renderersFactory = mAAssetTypeRendererFactory;
    }

    public static void h(f fVar, MAViewModelFactory<i> mAViewModelFactory) {
        fVar.viewModelFactory = mAViewModelFactory;
    }
}
