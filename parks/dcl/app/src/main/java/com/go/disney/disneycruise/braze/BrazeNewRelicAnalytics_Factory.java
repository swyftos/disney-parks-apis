package com.go.disney.disneycruise.braze;

import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class BrazeNewRelicAnalytics_Factory implements Factory<BrazeNewRelicAnalytics> {
    private final Provider<NewRelicAnalyticsHelper> newRelicAnalyticsHelperProvider;

    private BrazeNewRelicAnalytics_Factory(Provider<NewRelicAnalyticsHelper> provider) {
        this.newRelicAnalyticsHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public BrazeNewRelicAnalytics get() {
        return newInstance(this.newRelicAnalyticsHelperProvider.get());
    }

    public static BrazeNewRelicAnalytics_Factory create(Provider<NewRelicAnalyticsHelper> provider) {
        return new BrazeNewRelicAnalytics_Factory(provider);
    }

    public static BrazeNewRelicAnalytics newInstance(NewRelicAnalyticsHelper newRelicAnalyticsHelper) {
        return new BrazeNewRelicAnalytics(newRelicAnalyticsHelper);
    }
}
