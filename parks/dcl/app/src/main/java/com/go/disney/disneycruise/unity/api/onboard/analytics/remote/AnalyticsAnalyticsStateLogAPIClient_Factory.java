package com.go.disney.disneycruise.unity.api.onboard.analytics.remote;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AnalyticsAnalyticsStateLogAPIClient_Factory implements Factory<AnalyticsAnalyticsStateLogAPIClient> {
    private final Provider<DclOnBoardAnalyticsHelper> onBoardAnalyticsHelperProvider;

    private AnalyticsAnalyticsStateLogAPIClient_Factory(Provider<DclOnBoardAnalyticsHelper> provider) {
        this.onBoardAnalyticsHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public AnalyticsAnalyticsStateLogAPIClient get() {
        return newInstance(this.onBoardAnalyticsHelperProvider.get());
    }

    public static AnalyticsAnalyticsStateLogAPIClient_Factory create(Provider<DclOnBoardAnalyticsHelper> provider) {
        return new AnalyticsAnalyticsStateLogAPIClient_Factory(provider);
    }

    public static AnalyticsAnalyticsStateLogAPIClient newInstance(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new AnalyticsAnalyticsStateLogAPIClient(dclOnBoardAnalyticsHelper);
    }
}
