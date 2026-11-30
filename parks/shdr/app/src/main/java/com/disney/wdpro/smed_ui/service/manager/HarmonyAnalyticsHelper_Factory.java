package com.disney.wdpro.smed_ui.service.manager;

import com.disney.wdpro.analytics.AnalyticsHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class HarmonyAnalyticsHelper_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;

    public HarmonyAnalyticsHelper_Factory(Provider<AnalyticsHelper> provider) {
        this.analyticsHelperProvider = provider;
    }

    public static HarmonyAnalyticsHelper_Factory create(Provider<AnalyticsHelper> provider) {
        return new HarmonyAnalyticsHelper_Factory(provider);
    }

    public static HarmonyAnalyticsHelper newHarmonyAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        return new HarmonyAnalyticsHelper(analyticsHelper);
    }

    public static HarmonyAnalyticsHelper provideInstance(Provider<AnalyticsHelper> provider) {
        return new HarmonyAnalyticsHelper(provider.get());
    }

    @Override // javax.inject.Provider
    public HarmonyAnalyticsHelper get() {
        return provideInstance(this.analyticsHelperProvider);
    }
}
