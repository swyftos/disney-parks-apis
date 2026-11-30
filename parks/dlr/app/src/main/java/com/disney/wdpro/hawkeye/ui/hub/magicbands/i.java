package com.disney.wdpro.hawkeye.ui.hub.magicbands;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class i implements sk0.b<h> {
    private final tk0.j<MABannerFactory> bannerFactoryProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final tk0.j<MAHeaderHelper> headerHelperProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final tk0.j<MAViewModelFactory<k>> viewModelFactoryProvider;

    public static void a(h hVar, MABannerFactory mABannerFactory) {
        hVar.bannerFactory = mABannerFactory;
    }

    public static void b(h hVar, o oVar) {
        hVar.crashHelper = oVar;
    }

    public static void c(h hVar, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        hVar.dimensionTransformer = mADimensionSpecTransformer;
    }

    public static void d(h hVar, MAHeaderHelper mAHeaderHelper) {
        hVar.headerHelper = mAHeaderHelper;
    }

    public static void e(h hVar, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        hVar.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void f(h hVar, MAViewModelFactory<k> mAViewModelFactory) {
        hVar.viewModelFactory = mAViewModelFactory;
    }
}
