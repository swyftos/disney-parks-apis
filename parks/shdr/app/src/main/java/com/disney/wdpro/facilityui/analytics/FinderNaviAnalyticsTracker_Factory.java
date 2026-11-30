package com.disney.wdpro.facilityui.analytics;

import com.disney.wdpro.analytics.AnalyticsHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderNaviAnalyticsTracker_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;

    public FinderNaviAnalyticsTracker_Factory(Provider<AnalyticsHelper> provider) {
        this.analyticsHelperProvider = provider;
    }

    public static FinderNaviAnalyticsTracker_Factory create(Provider<AnalyticsHelper> provider) {
        return new FinderNaviAnalyticsTracker_Factory(provider);
    }

    public static FinderNaviAnalyticsTracker newFinderNaviAnalyticsTracker(AnalyticsHelper analyticsHelper) {
        return new FinderNaviAnalyticsTracker(analyticsHelper);
    }

    public static FinderNaviAnalyticsTracker provideInstance(Provider<AnalyticsHelper> provider) {
        return new FinderNaviAnalyticsTracker(provider.get());
    }

    @Override // javax.inject.Provider
    public FinderNaviAnalyticsTracker get() {
        return provideInstance(this.analyticsHelperProvider);
    }
}
