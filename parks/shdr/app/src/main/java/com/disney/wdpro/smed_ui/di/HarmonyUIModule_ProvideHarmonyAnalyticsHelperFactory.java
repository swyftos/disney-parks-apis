package com.disney.wdpro.smed_ui.di;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class HarmonyUIModule_ProvideHarmonyAnalyticsHelperFactory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final HarmonyUIModule module;

    public HarmonyUIModule_ProvideHarmonyAnalyticsHelperFactory(HarmonyUIModule harmonyUIModule, Provider<AnalyticsHelper> provider) {
        this.module = harmonyUIModule;
        this.analyticsHelperProvider = provider;
    }

    public static HarmonyUIModule_ProvideHarmonyAnalyticsHelperFactory create(HarmonyUIModule harmonyUIModule, Provider<AnalyticsHelper> provider) {
        return new HarmonyUIModule_ProvideHarmonyAnalyticsHelperFactory(harmonyUIModule, provider);
    }

    public static HarmonyAnalyticsHelper provideInstance(HarmonyUIModule harmonyUIModule, Provider<AnalyticsHelper> provider) {
        return proxyProvideHarmonyAnalyticsHelper(harmonyUIModule, provider.get());
    }

    public static HarmonyAnalyticsHelper proxyProvideHarmonyAnalyticsHelper(HarmonyUIModule harmonyUIModule, AnalyticsHelper analyticsHelper) {
        return (HarmonyAnalyticsHelper) Preconditions.checkNotNull(harmonyUIModule.provideHarmonyAnalyticsHelper(analyticsHelper), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public HarmonyAnalyticsHelper get() {
        return provideInstance(this.module, this.analyticsHelperProvider);
    }
}
