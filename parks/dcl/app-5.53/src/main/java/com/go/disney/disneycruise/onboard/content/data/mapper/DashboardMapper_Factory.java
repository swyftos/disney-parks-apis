package com.go.disney.disneycruise.onboard.content.data.mapper;

import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DashboardMapper_Factory implements Factory<DashboardMapper> {
    private final Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider;

    private DashboardMapper_Factory(Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        this.contentMetricsAnalyticsHelperProvider = contentMetricsAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DashboardMapper m1206get() {
        return newInstance((ContentMetricsAnalyticsHelper) this.contentMetricsAnalyticsHelperProvider.get());
    }

    public static DashboardMapper_Factory create(Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        return new DashboardMapper_Factory(contentMetricsAnalyticsHelperProvider);
    }

    public static DashboardMapper newInstance(ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        return new DashboardMapper(contentMetricsAnalyticsHelper);
    }
}
