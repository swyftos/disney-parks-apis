package com.disney.wdpro.hawkeye.ui.hub.manage.media.pin;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class j implements sk0.b<i> {
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final tk0.j<MAViewModelFactory<k>> viewModelFactoryProvider;

    public static void a(i iVar, o oVar) {
        iVar.crashHelper = oVar;
    }

    public static void b(i iVar, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        iVar.dimensionTransformer = mADimensionSpecTransformer;
    }

    public static void c(i iVar, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        iVar.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void d(i iVar, MAViewModelFactory<k> mAViewModelFactory) {
        iVar.viewModelFactory = mAViewModelFactory;
    }
}
