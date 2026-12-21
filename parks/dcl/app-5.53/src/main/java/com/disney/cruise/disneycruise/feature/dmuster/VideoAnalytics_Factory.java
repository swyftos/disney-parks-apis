package com.disney.cruise.disneycruise.feature.dmuster;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class VideoAnalytics_Factory implements Factory<VideoAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> helperProvider;

    private VideoAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> helperProvider) {
        this.helperProvider = helperProvider;
    }

    @Override // javax.inject.Provider
    public VideoAnalytics get() {
        return newInstance(this.helperProvider.get());
    }

    public static VideoAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> helperProvider) {
        return new VideoAnalytics_Factory(helperProvider);
    }

    public static VideoAnalytics newInstance(DclOnBoardAnalyticsHelper helper) {
        return new VideoAnalytics(helper);
    }
}
