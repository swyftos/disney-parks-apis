package yu;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class f implements jm0.e<bv.a<MALoaderLayout.Config>> {
    private final j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final e module;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private f(e eVar, j<MAAssetTypeRendererFactory> jVar, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
        this.module = eVar;
        this.rendererFactoryProvider = jVar;
        this.dimensionTransformerProvider = jVar2;
    }

    public static f a(e eVar, j<MAAssetTypeRendererFactory> jVar, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
        return new f(eVar, jVar, jVar2);
    }

    public static bv.a<MALoaderLayout.Config> c(e eVar, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        return (bv.a) i.e(eVar.a(mAAssetTypeRendererFactory, mADimensionSpecTransformer));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bv.a<MALoaderLayout.Config> get() {
        return c(this.module, (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (MADimensionSpecTransformer) this.dimensionTransformerProvider.get());
    }
}
