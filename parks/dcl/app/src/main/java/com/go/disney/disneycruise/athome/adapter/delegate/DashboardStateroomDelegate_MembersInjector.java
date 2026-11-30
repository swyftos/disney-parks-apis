package com.go.disney.disneycruise.athome.adapter.delegate;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DashboardStateroomDelegate_MembersInjector implements MembersInjector<DashboardStateroomDelegate> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;

    private DashboardStateroomDelegate_MembersInjector(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(DashboardStateroomDelegate instance) {
        injectAtHomeAnalytics(instance, this.atHomeAnalyticsProvider.get());
    }

    public static MembersInjector<DashboardStateroomDelegate> create(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        return new DashboardStateroomDelegate_MembersInjector(atHomeAnalyticsProvider);
    }

    public static void injectAtHomeAnalytics(DashboardStateroomDelegate instance, AtHomeAnalytics atHomeAnalytics) {
        instance.atHomeAnalytics = atHomeAnalytics;
    }
}
