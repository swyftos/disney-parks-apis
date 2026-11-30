package com.disney.wdpro.hawkeye.ui.hub.manage.change_theme;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements jm0.e<k> {
    private final jm0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionSpecTransformerProvider;
    private final jm0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private l(jm0.j<MAAssetTypeRendererFactory> jVar, jm0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
        this.rendererFactoryProvider = jVar;
        this.dimensionSpecTransformerProvider = jVar2;
    }

    public static l a(jm0.j<MAAssetTypeRendererFactory> jVar, jm0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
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
