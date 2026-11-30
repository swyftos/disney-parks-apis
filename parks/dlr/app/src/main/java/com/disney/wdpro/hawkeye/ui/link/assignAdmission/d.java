package com.disney.wdpro.hawkeye.ui.link.assignAdmission;

import android.view.accessibility.AccessibilityManager;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import tk0.j;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements sk0.b<c> {
    private final j<AccessibilityManager> accessibilityManagerProvider;
    private final j<MAAssetCache<l>> assetCacheProvider;
    private final j<MABannerFactory> bannerFactoryProvider;
    private final j<MACrossFadeAnimator> crossfadeAnimatorProvider;
    private final j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final j<MAHeaderHelper> headerHelperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<MAAssetTypeRendererFactory> renderersFactoryProvider;
    private final j<MAViewModelFactory<e>> viewModelFactoryProvider;

    public static void a(c cVar, AccessibilityManager accessibilityManager) {
        cVar.accessibilityManager = accessibilityManager;
    }

    public static void b(c cVar, MAAssetCache<l> mAAssetCache) {
        cVar.assetCache = mAAssetCache;
    }

    public static void c(c cVar, MABannerFactory mABannerFactory) {
        cVar.bannerFactory = mABannerFactory;
    }

    public static void d(c cVar, MACrossFadeAnimator mACrossFadeAnimator) {
        cVar.crossfadeAnimator = mACrossFadeAnimator;
    }

    public static void e(c cVar, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        cVar.dimensionTransformer = mADimensionSpecTransformer;
    }

    public static void f(c cVar, MAHeaderHelper mAHeaderHelper) {
        cVar.headerHelper = mAHeaderHelper;
    }

    public static void g(c cVar, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        cVar.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void h(c cVar, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        cVar.renderersFactory = mAAssetTypeRendererFactory;
    }

    public static void i(c cVar, MAViewModelFactory<e> mAViewModelFactory) {
        cVar.viewModelFactory = mAViewModelFactory;
    }
}
