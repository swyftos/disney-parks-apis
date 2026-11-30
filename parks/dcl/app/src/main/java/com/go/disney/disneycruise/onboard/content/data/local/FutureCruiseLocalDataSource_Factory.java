package com.go.disney.disneycruise.onboard.content.data.local;

import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FutureCruiseLocalDataSource_Factory implements Factory<FutureCruiseLocalDataSource> {
    private final Provider<FutureCruiseContentDatabase> contentDatabaseProvider;
    private final Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider;

    private FutureCruiseLocalDataSource_Factory(Provider<FutureCruiseContentDatabase> contentDatabaseProvider, Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        this.contentDatabaseProvider = contentDatabaseProvider;
        this.contentMetricsAnalyticsHelperProvider = contentMetricsAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public FutureCruiseLocalDataSource get() {
        return newInstance(this.contentDatabaseProvider.get(), this.contentMetricsAnalyticsHelperProvider.get());
    }

    public static FutureCruiseLocalDataSource_Factory create(Provider<FutureCruiseContentDatabase> contentDatabaseProvider, Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        return new FutureCruiseLocalDataSource_Factory(contentDatabaseProvider, contentMetricsAnalyticsHelperProvider);
    }

    public static FutureCruiseLocalDataSource newInstance(FutureCruiseContentDatabase contentDatabase, ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        return new FutureCruiseLocalDataSource(contentDatabase, contentMetricsAnalyticsHelper);
    }
}
