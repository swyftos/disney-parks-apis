package fy;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements e<b> {
    private final j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<MADefaultAssetTypeRendererFactory> rendererFactoryProvider;

    private c(j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar, j<MADefaultAssetTypeRendererFactory> jVar2, j<n> jVar3) {
        this.dimensionTransformerProvider = jVar;
        this.rendererFactoryProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static c a(j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar, j<MADefaultAssetTypeRendererFactory> jVar2, j<n> jVar3) {
        return new c(jVar, jVar2, jVar3);
    }

    public static b c(MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory, n nVar) {
        return new b(mADimensionSpecTransformer, mADefaultAssetTypeRendererFactory, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((MADimensionSpecTransformer) this.dimensionTransformerProvider.get(), (MADefaultAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
