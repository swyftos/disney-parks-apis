package com.disney.wdpro.park;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.analytics.FinderNaviAnalyticsTracker;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideFinderNaviAnalyticsTrackerFactory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final ParkLibModule module;

    public ParkLibModule_ProvideFinderNaviAnalyticsTrackerFactory(ParkLibModule parkLibModule, Provider<AnalyticsHelper> provider) {
        this.module = parkLibModule;
        this.analyticsHelperProvider = provider;
    }

    public static ParkLibModule_ProvideFinderNaviAnalyticsTrackerFactory create(ParkLibModule parkLibModule, Provider<AnalyticsHelper> provider) {
        return new ParkLibModule_ProvideFinderNaviAnalyticsTrackerFactory(parkLibModule, provider);
    }

    public static FinderNaviAnalyticsTracker provideInstance(ParkLibModule parkLibModule, Provider<AnalyticsHelper> provider) {
        return proxyProvideFinderNaviAnalyticsTracker(parkLibModule, provider.get());
    }

    public static FinderNaviAnalyticsTracker proxyProvideFinderNaviAnalyticsTracker(ParkLibModule parkLibModule, AnalyticsHelper analyticsHelper) {
        return (FinderNaviAnalyticsTracker) Preconditions.checkNotNull(parkLibModule.provideFinderNaviAnalyticsTracker(analyticsHelper), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public FinderNaviAnalyticsTracker get() {
        return provideInstance(this.module, this.analyticsHelperProvider);
    }
}
