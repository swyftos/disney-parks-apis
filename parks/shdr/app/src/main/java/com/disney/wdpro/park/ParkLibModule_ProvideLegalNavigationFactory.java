package com.disney.wdpro.park;

import android.content.Context;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.park.helpers.LegalNavigation;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideLegalNavigationFactory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<Context> contextProvider;
    private final ParkLibModule module;

    public ParkLibModule_ProvideLegalNavigationFactory(ParkLibModule parkLibModule, Provider<Context> provider, Provider<AnalyticsHelper> provider2) {
        this.module = parkLibModule;
        this.contextProvider = provider;
        this.analyticsHelperProvider = provider2;
    }

    public static ParkLibModule_ProvideLegalNavigationFactory create(ParkLibModule parkLibModule, Provider<Context> provider, Provider<AnalyticsHelper> provider2) {
        return new ParkLibModule_ProvideLegalNavigationFactory(parkLibModule, provider, provider2);
    }

    public static LegalNavigation provideInstance(ParkLibModule parkLibModule, Provider<Context> provider, Provider<AnalyticsHelper> provider2) {
        return proxyProvideLegalNavigation(parkLibModule, provider.get(), provider2.get());
    }

    public static LegalNavigation proxyProvideLegalNavigation(ParkLibModule parkLibModule, Context context, AnalyticsHelper analyticsHelper) {
        return (LegalNavigation) Preconditions.checkNotNull(parkLibModule.provideLegalNavigation(context, analyticsHelper), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public LegalNavigation get() {
        return provideInstance(this.module, this.contextProvider, this.analyticsHelperProvider);
    }
}
