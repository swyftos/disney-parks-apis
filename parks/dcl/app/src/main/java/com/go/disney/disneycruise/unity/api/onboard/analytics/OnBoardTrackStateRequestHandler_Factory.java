package com.go.disney.disneycruise.unity.api.onboard.analytics;

import com.go.disney.disneycruise.unity.api.onboard.analytics.remote.AnalyticsAnalyticsStateLogAPIClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnBoardTrackStateRequestHandler_Factory implements Factory<OnBoardTrackStateRequestHandler> {
    private final Provider<AnalyticsAnalyticsStateLogAPIClient> analyticsAnalyticsStateLogAPIClientProvider;

    private OnBoardTrackStateRequestHandler_Factory(Provider<AnalyticsAnalyticsStateLogAPIClient> provider) {
        this.analyticsAnalyticsStateLogAPIClientProvider = provider;
    }

    @Override // javax.inject.Provider
    public OnBoardTrackStateRequestHandler get() {
        return newInstance(this.analyticsAnalyticsStateLogAPIClientProvider.get());
    }

    public static OnBoardTrackStateRequestHandler_Factory create(Provider<AnalyticsAnalyticsStateLogAPIClient> provider) {
        return new OnBoardTrackStateRequestHandler_Factory(provider);
    }

    public static OnBoardTrackStateRequestHandler newInstance(AnalyticsAnalyticsStateLogAPIClient analyticsAnalyticsStateLogAPIClient) {
        return new OnBoardTrackStateRequestHandler(analyticsAnalyticsStateLogAPIClient);
    }
}
