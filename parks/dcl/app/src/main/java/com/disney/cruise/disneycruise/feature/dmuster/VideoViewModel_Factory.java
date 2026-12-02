package com.disney.cruise.disneycruise.feature.dmuster;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
