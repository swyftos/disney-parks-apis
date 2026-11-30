package com.disney.wdpro.ma.view_commons.configs;

import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPaddingFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MAContainerConfigFactory_Factory implements e<MAContainerConfigFactory> {
    private final j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final j<MAPaddingFactory> paddingFactoryProvider;

    private MAContainerConfigFactory_Factory(j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar, j<MAPaddingFactory> jVar2) {
        this.dimensionTransformerProvider = jVar;
        this.paddingFactoryProvider = jVar2;
    }

    public static MAContainerConfigFactory_Factory create(j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar, j<MAPaddingFactory> jVar2) {
        return new MAContainerConfigFactory_Factory(jVar, jVar2);
    }

    public static MAContainerConfigFactory newInstance(MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, MAPaddingFactory mAPaddingFactory) {
        return new MAContainerConfigFactory(mADimensionSpecTransformer, mAPaddingFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAContainerConfigFactory m7get() {
        return newInstance((MADimensionSpecTransformer) this.dimensionTransformerProvider.get(), (MAPaddingFactory) this.paddingFactoryProvider.get());
    }
}
