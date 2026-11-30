package com.disney.wdpro.ma.support.images.peptasia;

import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class MAImagePeptasiaLoader_Factory implements e<MAImagePeptasiaLoader> {
    private final j<n> crashHelperProvider;
    private final j<Integer> defaultColorProvider;
    private final j<MAFontDrawableCropStrategyFactory> fontCropStrategyFactoryProvider;

    private MAImagePeptasiaLoader_Factory(j<n> jVar, j<Integer> jVar2, j<MAFontDrawableCropStrategyFactory> jVar3) {
        this.crashHelperProvider = jVar;
        this.defaultColorProvider = jVar2;
        this.fontCropStrategyFactoryProvider = jVar3;
    }

    public static MAImagePeptasiaLoader_Factory create(j<n> jVar, j<Integer> jVar2, j<MAFontDrawableCropStrategyFactory> jVar3) {
        return new MAImagePeptasiaLoader_Factory(jVar, jVar2, jVar3);
    }

    public static MAImagePeptasiaLoader newInstance(n nVar, int i, MAFontDrawableCropStrategyFactory mAFontDrawableCropStrategyFactory) {
        return new MAImagePeptasiaLoader(nVar, i, mAFontDrawableCropStrategyFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImagePeptasiaLoader m20get() {
        return newInstance((n) this.crashHelperProvider.get(), ((Integer) this.defaultColorProvider.get()).intValue(), (MAFontDrawableCropStrategyFactory) this.fontCropStrategyFactoryProvider.get());
    }
}
