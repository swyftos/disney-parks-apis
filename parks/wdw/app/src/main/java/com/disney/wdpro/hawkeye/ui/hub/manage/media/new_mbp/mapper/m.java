package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements jm0.e<l> {
    private final jm0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final jm0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private m(jm0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar, jm0.j<MAAssetTypeRendererFactory> jVar2) {
        this.dimensionTransformerProvider = jVar;
        this.rendererFactoryProvider = jVar2;
    }

    public static m a(jm0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar, jm0.j<MAAssetTypeRendererFactory> jVar2) {
        return new m(jVar, jVar2);
    }

    public static l c(MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        return new l(mADimensionSpecTransformer, mAAssetTypeRendererFactory);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((MADimensionSpecTransformer) this.dimensionTransformerProvider.get(), (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get());
    }
}
