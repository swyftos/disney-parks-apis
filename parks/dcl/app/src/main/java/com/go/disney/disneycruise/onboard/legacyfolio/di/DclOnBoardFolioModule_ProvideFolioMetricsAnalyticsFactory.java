package com.go.disney.disneycruise.onboard.legacyfolio.di;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.onboard.legacyfolio.analytics.FolioMetricsAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardFolioModule_ProvideFolioMetricsAnalyticsFactory implements Factory<FolioMetricsAnalytics> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final DclOnBoardFolioModule module;

    private DclOnBoardFolioModule_ProvideFolioMetricsAnalyticsFactory(DclOnBoardFolioModule module, Provider<AppMetricsHelper> appMetricsHelperProvider) {
        this.module = module;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
    }

    @Override // javax.inject.Provider
    public FolioMetricsAnalytics get() {
        return provideFolioMetricsAnalytics(this.module, this.appMetricsHelperProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideFolioMetricsAnalyticsFactory create(DclOnBoardFolioModule module, Provider<AppMetricsHelper> appMetricsHelperProvider) {
        return new DclOnBoardFolioModule_ProvideFolioMetricsAnalyticsFactory(module, appMetricsHelperProvider);
    }

    public static FolioMetricsAnalytics provideFolioMetricsAnalytics(DclOnBoardFolioModule instance, AppMetricsHelper appMetricsHelper) {
        return (FolioMetricsAnalytics) Preconditions.checkNotNullFromProvides(instance.provideFolioMetricsAnalytics(appMetricsHelper));
    }
}
