package com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionBookedExperienceOptionViewTypeProvider_Factory implements e<OrionBookedExperienceOptionViewTypeProvider> {
    private final j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> pixelDimensionTransformerProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;

    private OrionBookedExperienceOptionViewTypeProvider_Factory(j<MAAssetTypeRendererFactory> jVar, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
        this.rendererFactoryProvider = jVar;
        this.pixelDimensionTransformerProvider = jVar2;
    }

    public static OrionBookedExperienceOptionViewTypeProvider_Factory create(j<MAAssetTypeRendererFactory> jVar, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
        return new OrionBookedExperienceOptionViewTypeProvider_Factory(jVar, jVar2);
    }

    public static OrionBookedExperienceOptionViewTypeProvider newInstance(MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        return new OrionBookedExperienceOptionViewTypeProvider(mAAssetTypeRendererFactory, mADimensionSpecTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionBookedExperienceOptionViewTypeProvider m27get() {
        return newInstance((MAAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (MADimensionSpecTransformer) this.pixelDimensionTransformerProvider.get());
    }
}
