package com.go.disney.disneycruise.unity.api.onboard.analytics;

import com.go.disney.disneycruise.unity.api.onboard.analytics.remote.AnalyticsActionLogAPIClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnBoardTrackActionRequestHandler_Factory implements Factory<OnBoardTrackActionRequestHandler> {
    private final Provider<AnalyticsActionLogAPIClient> analyticsActionLogAPIClientProvider;

    private OnBoardTrackActionRequestHandler_Factory(Provider<AnalyticsActionLogAPIClient> provider) {
        this.analyticsActionLogAPIClientProvider = provider;
    }

    @Override // javax.inject.Provider
    public OnBoardTrackActionRequestHandler get() {
        return newInstance(this.analyticsActionLogAPIClientProvider.get());
    }

    public static OnBoardTrackActionRequestHandler_Factory create(Provider<AnalyticsActionLogAPIClient> provider) {
        return new OnBoardTrackActionRequestHandler_Factory(provider);
    }

    public static OnBoardTrackActionRequestHandler newInstance(AnalyticsActionLogAPIClient analyticsActionLogAPIClient) {
        return new OnBoardTrackActionRequestHandler(analyticsActionLogAPIClient);
    }
}
