package com.disney.wdpro.hawkeye.ui.link.scan;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements sk0.b<HawkeyeScanTabFragment> {
    private final j<MABannerFactory> bannerFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<com.disney.wdpro.hawkeye.ui.link.scan.adapter.b> scanTabAdapterProvider;
    private final j<MAViewModelFactory<h>> viewModelFactoryProvider;

    public static void a(HawkeyeScanTabFragment hawkeyeScanTabFragment, MABannerFactory mABannerFactory) {
        hawkeyeScanTabFragment.bannerFactory = mABannerFactory;
    }

    public static void b(HawkeyeScanTabFragment hawkeyeScanTabFragment, o oVar) {
        hawkeyeScanTabFragment.crashHelper = oVar;
    }

    public static void c(HawkeyeScanTabFragment hawkeyeScanTabFragment, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        hawkeyeScanTabFragment.dimensionTransformer = mADimensionSpecTransformer;
    }

    public static void d(HawkeyeScanTabFragment hawkeyeScanTabFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        hawkeyeScanTabFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void e(HawkeyeScanTabFragment hawkeyeScanTabFragment, com.disney.wdpro.hawkeye.ui.link.scan.adapter.b bVar) {
        hawkeyeScanTabFragment.scanTabAdapter = bVar;
    }

    public static void f(HawkeyeScanTabFragment hawkeyeScanTabFragment, MAViewModelFactory<h> mAViewModelFactory) {
        hawkeyeScanTabFragment.viewModelFactory = mAViewModelFactory;
    }
}
