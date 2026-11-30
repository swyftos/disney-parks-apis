package com.disney.wdpro.ma.das.ui.common.config;

import android.content.Context;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPaddingFactory;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasUIComponentConfigProvider_Factory implements e<DasUIComponentConfigProvider> {
    private final j<Context> contextProvider;
    private final j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final j<MAPaddingFactory> paddingFactoryProvider;

    private DasUIComponentConfigProvider_Factory(j<Context> jVar, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2, j<MAPaddingFactory> jVar3) {
        this.contextProvider = jVar;
        this.dimensionTransformerProvider = jVar2;
        this.paddingFactoryProvider = jVar3;
    }

    public static DasUIComponentConfigProvider_Factory create(j<Context> jVar, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2, j<MAPaddingFactory> jVar3) {
        return new DasUIComponentConfigProvider_Factory(jVar, jVar2, jVar3);
    }

    public static DasUIComponentConfigProvider newInstance(Context context, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, MAPaddingFactory mAPaddingFactory) {
        return new DasUIComponentConfigProvider(context, mADimensionSpecTransformer, mAPaddingFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasUIComponentConfigProvider m153get() {
        return newInstance((Context) this.contextProvider.get(), (MADimensionSpecTransformer) this.dimensionTransformerProvider.get(), (MAPaddingFactory) this.paddingFactoryProvider.get());
    }
}
