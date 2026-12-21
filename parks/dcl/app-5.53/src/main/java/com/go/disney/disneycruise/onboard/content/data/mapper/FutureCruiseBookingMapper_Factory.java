package com.go.disney.disneycruise.onboard.content.data.mapper;

import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FutureCruiseBookingMapper_Factory implements Factory<FutureCruiseBookingMapper> {
    private final Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider;

    private FutureCruiseBookingMapper_Factory(Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        this.contentMetricsAnalyticsHelperProvider = contentMetricsAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FutureCruiseBookingMapper m1207get() {
        return newInstance((ContentMetricsAnalyticsHelper) this.contentMetricsAnalyticsHelperProvider.get());
    }

    public static FutureCruiseBookingMapper_Factory create(Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        return new FutureCruiseBookingMapper_Factory(contentMetricsAnalyticsHelperProvider);
    }

    public static FutureCruiseBookingMapper newInstance(ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        return new FutureCruiseBookingMapper(contentMetricsAnalyticsHelper);
    }
}
