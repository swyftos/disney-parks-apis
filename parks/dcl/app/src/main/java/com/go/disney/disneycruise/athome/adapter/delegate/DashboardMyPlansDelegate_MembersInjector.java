package com.go.disney.disneycruise.athome.adapter.delegate;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DashboardMyPlansDelegate_MembersInjector implements MembersInjector<DashboardMyPlansDelegate> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;

    private DashboardMyPlansDelegate_MembersInjector(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(DashboardMyPlansDelegate instance) {
        injectAtHomeAnalytics(instance, this.atHomeAnalyticsProvider.get());
    }

    public static MembersInjector<DashboardMyPlansDelegate> create(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        return new DashboardMyPlansDelegate_MembersInjector(atHomeAnalyticsProvider);
    }

    public static void injectAtHomeAnalytics(DashboardMyPlansDelegate instance, AtHomeAnalytics atHomeAnalytics) {
        instance.atHomeAnalytics = atHomeAnalytics;
    }
}
