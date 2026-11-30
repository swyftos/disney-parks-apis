package com.disney.wdpro.hawkeye.ui.hub.party;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.ui.hub.party.adapter.i;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements sk0.b<HawkeyePartyScreenFragment> {
    private final j<o> crashHelperProvider;
    private final j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final j<i> recyclerViewAdapterProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<gv.a> screenHeaderProvider;
    private final j<MAViewModelFactory<g>> viewModelFactoryProvider;

    public static void a(HawkeyePartyScreenFragment hawkeyePartyScreenFragment, o oVar) {
        hawkeyePartyScreenFragment.crashHelper = oVar;
    }

    public static void b(HawkeyePartyScreenFragment hawkeyePartyScreenFragment, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        hawkeyePartyScreenFragment.dimensionTransformer = mADimensionSpecTransformer;
    }

    public static void c(HawkeyePartyScreenFragment hawkeyePartyScreenFragment, i iVar) {
        hawkeyePartyScreenFragment.recyclerViewAdapter = iVar;
    }

    public static void d(HawkeyePartyScreenFragment hawkeyePartyScreenFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        hawkeyePartyScreenFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void e(HawkeyePartyScreenFragment hawkeyePartyScreenFragment, gv.a aVar) {
        hawkeyePartyScreenFragment.screenHeader = aVar;
    }

    public static void f(HawkeyePartyScreenFragment hawkeyePartyScreenFragment, MAViewModelFactory<g> mAViewModelFactory) {
        hawkeyePartyScreenFragment.viewModelFactory = mAViewModelFactory;
    }
}
