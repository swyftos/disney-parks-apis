package com.go.disney.disneycruise.unity.api.onboard.analytics;

import com.go.disney.disneycruise.unity.api.onboard.analytics.remote.AnalyticsActionLogAPIClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnBoardTrackActionRequestHandler_Factory implements Factory<OnBoardTrackActionRequestHandler> {
    private final Provider<AnalyticsActionLogAPIClient> analyticsActionLogAPIClientProvider;

    private OnBoardTrackActionRequestHandler_Factory(Provider<AnalyticsActionLogAPIClient> provider) {
        this.analyticsActionLogAPIClientProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnBoardTrackActionRequestHandler m1664get() {
        return newInstance((AnalyticsActionLogAPIClient) this.analyticsActionLogAPIClientProvider.get());
    }

    public static OnBoardTrackActionRequestHandler_Factory create(Provider<AnalyticsActionLogAPIClient> provider) {
        return new OnBoardTrackActionRequestHandler_Factory(provider);
    }

    public static OnBoardTrackActionRequestHandler newInstance(AnalyticsActionLogAPIClient analyticsActionLogAPIClient) {
        return new OnBoardTrackActionRequestHandler(analyticsActionLogAPIClient);
    }
}
