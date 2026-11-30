package com.go.disney.disneycruise.unity.api.onboard.analytics.remote;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AnalyticsActionLogAPIClient_Factory implements Factory<AnalyticsActionLogAPIClient> {
    private final Provider<DclOnBoardAnalyticsHelper> onBoardAnalyticsHelperProvider;

    private AnalyticsActionLogAPIClient_Factory(Provider<DclOnBoardAnalyticsHelper> provider) {
        this.onBoardAnalyticsHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public AnalyticsActionLogAPIClient get() {
        return newInstance(this.onBoardAnalyticsHelperProvider.get());
    }

    public static AnalyticsActionLogAPIClient_Factory create(Provider<DclOnBoardAnalyticsHelper> provider) {
        return new AnalyticsActionLogAPIClient_Factory(provider);
    }

    public static AnalyticsActionLogAPIClient newInstance(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new AnalyticsActionLogAPIClient(dclOnBoardAnalyticsHelper);
    }
}
