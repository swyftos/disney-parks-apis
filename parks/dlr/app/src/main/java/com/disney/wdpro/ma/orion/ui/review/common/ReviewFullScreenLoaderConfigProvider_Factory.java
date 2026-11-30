package com.disney.wdpro.ma.orion.ui.review.common;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class ReviewFullScreenLoaderConfigProvider_Factory implements e<ReviewFullScreenLoaderConfigProvider> {
    private final j<MAAssetTypeRendererFactory> assetRendererFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionSpecToPixelTransformerProvider;

    private ReviewFullScreenLoaderConfigProvider_Factory(j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar, j<MAAssetTypeRendererFactory> jVar2, j<o> jVar3) {
        this.dimensionSpecToPixelTransformerProvider = jVar;
        this.assetRendererFactoryProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static ReviewFullScreenLoaderConfigProvider_Factory create(j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar, j<MAAssetTypeRendererFactory> jVar2, j<o> jVar3) {
        return new ReviewFullScreenLoaderConfigProvider_Factory(jVar, jVar2, jVar3);
    }

    public static ReviewFullScreenLoaderConfigProvider newInstance(MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, o oVar) {
        return new ReviewFullScreenLoaderConfigProvider(mADimensionSpecTransformer, mAAssetTypeRendererFactory, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewFullScreenLoaderConfigProvider m811get() {
        return newInstance((MADimensionSpecTransformer) this.dimensionSpecToPixelTransformerProvider.get(), (MAAssetTypeRendererFactory) this.assetRendererFactoryProvider.get(), (o) this.crashHelperProvider.get());
    }
}
