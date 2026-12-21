package com.go.disney.disneycruise.unity.api.onboard.analytics;

import com.go.disney.disneycruise.unity.api.onboard.analytics.remote.AnalyticsAnalyticsStateLogAPIClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnBoardTrackStateRequestHandler_Factory implements Factory<OnBoardTrackStateRequestHandler> {
    private final Provider<AnalyticsAnalyticsStateLogAPIClient> analyticsAnalyticsStateLogAPIClientProvider;

    private OnBoardTrackStateRequestHandler_Factory(Provider<AnalyticsAnalyticsStateLogAPIClient> provider) {
        this.analyticsAnalyticsStateLogAPIClientProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnBoardTrackStateRequestHandler m1665get() {
        return newInstance((AnalyticsAnalyticsStateLogAPIClient) this.analyticsAnalyticsStateLogAPIClientProvider.get());
    }

    public static OnBoardTrackStateRequestHandler_Factory create(Provider<AnalyticsAnalyticsStateLogAPIClient> provider) {
        return new OnBoardTrackStateRequestHandler_Factory(provider);
    }

    public static OnBoardTrackStateRequestHandler newInstance(AnalyticsAnalyticsStateLogAPIClient analyticsAnalyticsStateLogAPIClient) {
        return new OnBoardTrackStateRequestHandler(analyticsAnalyticsStateLogAPIClient);
    }
}
