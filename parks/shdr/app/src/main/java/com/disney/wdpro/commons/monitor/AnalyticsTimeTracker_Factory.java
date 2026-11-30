package com.disney.wdpro.commons.monitor;

import com.disney.wdpro.analytics.AnalyticsHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AnalyticsTimeTracker_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;

    public AnalyticsTimeTracker_Factory(Provider<AnalyticsHelper> provider) {
        this.analyticsHelperProvider = provider;
    }

    public static AnalyticsTimeTracker_Factory create(Provider<AnalyticsHelper> provider) {
        return new AnalyticsTimeTracker_Factory(provider);
    }

    public static AnalyticsTimeTracker newAnalyticsTimeTracker(AnalyticsHelper analyticsHelper) {
        return new AnalyticsTimeTracker(analyticsHelper);
    }

    public static AnalyticsTimeTracker provideInstance(Provider<AnalyticsHelper> provider) {
        return new AnalyticsTimeTracker(provider.get());
    }

    @Override // javax.inject.Provider
    public AnalyticsTimeTracker get() {
        return provideInstance(this.analyticsHelperProvider);
    }
}
