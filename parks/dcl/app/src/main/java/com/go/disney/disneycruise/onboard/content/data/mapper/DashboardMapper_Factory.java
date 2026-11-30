package com.go.disney.disneycruise.onboard.content.data.mapper;

import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DashboardMapper_Factory implements Factory<DashboardMapper> {
    private final Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider;

    private DashboardMapper_Factory(Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        this.contentMetricsAnalyticsHelperProvider = contentMetricsAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public DashboardMapper get() {
        return newInstance(this.contentMetricsAnalyticsHelperProvider.get());
    }

    public static DashboardMapper_Factory create(Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        return new DashboardMapper_Factory(contentMetricsAnalyticsHelperProvider);
    }

    public static DashboardMapper newInstance(ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        return new DashboardMapper(contentMetricsAnalyticsHelper);
    }
}
