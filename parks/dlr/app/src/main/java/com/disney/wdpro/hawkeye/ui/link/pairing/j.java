package com.disney.wdpro.hawkeye.ui.link.pairing;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class j implements tk0.e<i> {
    private final tk0.j<MAAssetTypeRendererFactory> assetTypeRendererFactoryProvider;
    private final tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionSpecTransformerProvider;

    private j(tk0.j<MAAssetTypeRendererFactory> jVar, tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
        this.assetTypeRendererFactoryProvider = jVar;
        this.dimensionSpecTransformerProvider = jVar2;
    }

    public static j a(tk0.j<MAAssetTypeRendererFactory> jVar, tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
        return new j(jVar, jVar2);
    }

    public static i c(MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        return new i(mAAssetTypeRendererFactory, mADimensionSpecTransformer);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((MAAssetTypeRendererFactory) this.assetTypeRendererFactoryProvider.get(), (MADimensionSpecTransformer) this.dimensionSpecTransformerProvider.get());
    }
}
