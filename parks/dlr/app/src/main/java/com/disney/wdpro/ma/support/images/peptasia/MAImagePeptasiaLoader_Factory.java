package com.disney.wdpro.ma.support.images.peptasia;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
public final class MAImagePeptasiaLoader_Factory implements e<MAImagePeptasiaLoader> {
    private final j<o> crashHelperProvider;
    private final j<Integer> defaultColorProvider;
    private final j<MAFontDrawableCropStrategyFactory> fontCropStrategyFactoryProvider;

    private MAImagePeptasiaLoader_Factory(j<o> jVar, j<Integer> jVar2, j<MAFontDrawableCropStrategyFactory> jVar3) {
        this.crashHelperProvider = jVar;
        this.defaultColorProvider = jVar2;
        this.fontCropStrategyFactoryProvider = jVar3;
    }

    public static MAImagePeptasiaLoader_Factory create(j<o> jVar, j<Integer> jVar2, j<MAFontDrawableCropStrategyFactory> jVar3) {
        return new MAImagePeptasiaLoader_Factory(jVar, jVar2, jVar3);
    }

    public static MAImagePeptasiaLoader newInstance(o oVar, int i, MAFontDrawableCropStrategyFactory mAFontDrawableCropStrategyFactory) {
        return new MAImagePeptasiaLoader(oVar, i, mAFontDrawableCropStrategyFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImagePeptasiaLoader m9get() {
        return newInstance((o) this.crashHelperProvider.get(), ((Integer) this.defaultColorProvider.get()).intValue(), (MAFontDrawableCropStrategyFactory) this.fontCropStrategyFactoryProvider.get());
    }
}
