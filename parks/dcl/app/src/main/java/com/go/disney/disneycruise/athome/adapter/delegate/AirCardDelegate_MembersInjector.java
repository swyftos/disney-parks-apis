package com.go.disney.disneycruise.athome.adapter.delegate;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AirCardDelegate_MembersInjector implements MembersInjector<AirCardDelegate> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;

    private AirCardDelegate_MembersInjector(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(AirCardDelegate instance) {
        injectAtHomeAnalytics(instance, this.atHomeAnalyticsProvider.get());
    }

    public static MembersInjector<AirCardDelegate> create(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        return new AirCardDelegate_MembersInjector(atHomeAnalyticsProvider);
    }

    public static void injectAtHomeAnalytics(AirCardDelegate instance, AtHomeAnalytics atHomeAnalytics) {
        instance.atHomeAnalytics = atHomeAnalytics;
    }
}
