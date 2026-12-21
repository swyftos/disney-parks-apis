package com.disney.cruise.disneycruise.feature.dmuster;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class VideoViewModel_Factory implements Factory<VideoViewModel> {
    private final Provider<VideoAnalytics> videoAnalyticsProvider;

    private VideoViewModel_Factory(Provider<VideoAnalytics> videoAnalyticsProvider) {
        this.videoAnalyticsProvider = videoAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public VideoViewModel get() {
        return newInstance(this.videoAnalyticsProvider.get());
    }

    public static VideoViewModel_Factory create(Provider<VideoAnalytics> videoAnalyticsProvider) {
        return new VideoViewModel_Factory(videoAnalyticsProvider);
    }

    public static VideoViewModel newInstance(VideoAnalytics videoAnalytics) {
        return new VideoViewModel(videoAnalytics);
    }
}
