package com.disney.wdpro.hawkeye.ui.hub.manage.change_theme;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class l implements tk0.e<k> {
    private final tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionSpecTransformerProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private l(tk0.j<MAAssetTypeRendererFactory> jVar, tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
        this.rendererFactoryProvider = jVar;
        this.dimensionSpecTransformerProvider = jVar2;
    }

    public static l a(tk0.j<MAAssetTypeRendererFactory> jVar, tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
        return new l(jVar, jVar2);
    }

    public static k c(MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        return new k(mAAssetTypeRendererFactory, mADimensionSpecTransformer);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((MAAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (MADimensionSpecTransformer) this.dimensionSpecTransformerProvider.get());
    }
}
