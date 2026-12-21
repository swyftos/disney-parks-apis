package com.go.disney.disneycruise.onboard.content.data.local;

import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FutureCruiseLocalDataSource_Factory implements Factory<FutureCruiseLocalDataSource> {
    private final Provider<FutureCruiseContentDatabase> contentDatabaseProvider;
    private final Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider;

    private FutureCruiseLocalDataSource_Factory(Provider<FutureCruiseContentDatabase> contentDatabaseProvider, Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        this.contentDatabaseProvider = contentDatabaseProvider;
        this.contentMetricsAnalyticsHelperProvider = contentMetricsAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FutureCruiseLocalDataSource m1204get() {
        return newInstance((FutureCruiseContentDatabase) this.contentDatabaseProvider.get(), (ContentMetricsAnalyticsHelper) this.contentMetricsAnalyticsHelperProvider.get());
    }

    public static FutureCruiseLocalDataSource_Factory create(Provider<FutureCruiseContentDatabase> contentDatabaseProvider, Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        return new FutureCruiseLocalDataSource_Factory(contentDatabaseProvider, contentMetricsAnalyticsHelperProvider);
    }

    public static FutureCruiseLocalDataSource newInstance(FutureCruiseContentDatabase contentDatabase, ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        return new FutureCruiseLocalDataSource(contentDatabase, contentMetricsAnalyticsHelper);
    }
}
