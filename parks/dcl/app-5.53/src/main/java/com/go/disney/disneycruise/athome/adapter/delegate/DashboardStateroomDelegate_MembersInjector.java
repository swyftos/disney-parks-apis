package com.go.disney.disneycruise.athome.adapter.delegate;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DashboardStateroomDelegate_MembersInjector implements MembersInjector<DashboardStateroomDelegate> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;

    private DashboardStateroomDelegate_MembersInjector(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
    }

    public void injectMembers(DashboardStateroomDelegate instance) {
        injectAtHomeAnalytics(instance, (AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
    }

    public static MembersInjector<DashboardStateroomDelegate> create(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        return new DashboardStateroomDelegate_MembersInjector(atHomeAnalyticsProvider);
    }

    public static void injectAtHomeAnalytics(DashboardStateroomDelegate instance, AtHomeAnalytics atHomeAnalytics) {
        instance.atHomeAnalytics = atHomeAnalytics;
    }
}
