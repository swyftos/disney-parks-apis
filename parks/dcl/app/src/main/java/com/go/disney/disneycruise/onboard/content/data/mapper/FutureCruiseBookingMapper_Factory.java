package com.go.disney.disneycruise.onboard.content.data.mapper;

import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FutureCruiseBookingMapper_Factory implements Factory<FutureCruiseBookingMapper> {
    private final Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider;

    private FutureCruiseBookingMapper_Factory(Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        this.contentMetricsAnalyticsHelperProvider = contentMetricsAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public FutureCruiseBookingMapper get() {
        return newInstance(this.contentMetricsAnalyticsHelperProvider.get());
    }

    public static FutureCruiseBookingMapper_Factory create(Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        return new FutureCruiseBookingMapper_Factory(contentMetricsAnalyticsHelperProvider);
    }

    public static FutureCruiseBookingMapper newInstance(ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        return new FutureCruiseBookingMapper(contentMetricsAnalyticsHelper);
    }
}
