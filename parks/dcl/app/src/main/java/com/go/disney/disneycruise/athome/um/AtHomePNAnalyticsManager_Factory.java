package com.go.disney.disneycruise.athome.um;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomePNAnalyticsManager_Factory implements Factory<AtHomePNAnalyticsManager> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;

    private AtHomePNAnalyticsManager_Factory(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public AtHomePNAnalyticsManager get() {
        return newInstance(this.atHomeAnalyticsProvider.get());
    }

    public static AtHomePNAnalyticsManager_Factory create(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        return new AtHomePNAnalyticsManager_Factory(atHomeAnalyticsProvider);
    }

    public static AtHomePNAnalyticsManager newInstance(AtHomeAnalytics atHomeAnalytics) {
        return new AtHomePNAnalyticsManager(atHomeAnalytics);
    }
}
