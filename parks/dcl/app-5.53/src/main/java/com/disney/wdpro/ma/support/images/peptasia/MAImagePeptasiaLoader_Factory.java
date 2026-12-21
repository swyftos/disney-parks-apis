package com.disney.wdpro.ma.support.images.peptasia;

import com.disney.wdpro.analytics.CrashHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MAImagePeptasiaLoader_Factory implements Factory<MAImagePeptasiaLoader> {
    private final Provider<CrashHelper> crashHelperProvider;
    private final Provider<Integer> defaultColorProvider;
    private final Provider<MAFontDrawableCropStrategyFactory> fontCropStrategyFactoryProvider;

    public MAImagePeptasiaLoader_Factory(Provider<CrashHelper> provider, Provider<Integer> provider2, Provider<MAFontDrawableCropStrategyFactory> provider3) {
        this.crashHelperProvider = provider;
        this.defaultColorProvider = provider2;
        this.fontCropStrategyFactoryProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImagePeptasiaLoader m9782get() {
        return newInstance((CrashHelper) this.crashHelperProvider.get(), ((Integer) this.defaultColorProvider.get()).intValue(), (MAFontDrawableCropStrategyFactory) this.fontCropStrategyFactoryProvider.get());
    }

    public static MAImagePeptasiaLoader_Factory create(Provider<CrashHelper> provider, Provider<Integer> provider2, Provider<MAFontDrawableCropStrategyFactory> provider3) {
        return new MAImagePeptasiaLoader_Factory(provider, provider2, provider3);
    }

    public static MAImagePeptasiaLoader newInstance(CrashHelper crashHelper, int i, MAFontDrawableCropStrategyFactory mAFontDrawableCropStrategyFactory) {
        return new MAImagePeptasiaLoader(crashHelper, i, mAFontDrawableCropStrategyFactory);
    }
}
