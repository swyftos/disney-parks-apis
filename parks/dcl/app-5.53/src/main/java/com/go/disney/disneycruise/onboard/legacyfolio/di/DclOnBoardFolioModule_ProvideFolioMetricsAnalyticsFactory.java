package com.go.disney.disneycruise.onboard.legacyfolio.di;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.onboard.legacyfolio.analytics.FolioMetricsAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardFolioModule_ProvideFolioMetricsAnalyticsFactory implements Factory<FolioMetricsAnalytics> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final DclOnBoardFolioModule module;

    private DclOnBoardFolioModule_ProvideFolioMetricsAnalyticsFactory(DclOnBoardFolioModule module, Provider<AppMetricsHelper> appMetricsHelperProvider) {
        this.module = module;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioMetricsAnalytics m1587get() {
        return provideFolioMetricsAnalytics(this.module, (AppMetricsHelper) this.appMetricsHelperProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideFolioMetricsAnalyticsFactory create(DclOnBoardFolioModule module, Provider<AppMetricsHelper> appMetricsHelperProvider) {
        return new DclOnBoardFolioModule_ProvideFolioMetricsAnalyticsFactory(module, appMetricsHelperProvider);
    }

    public static FolioMetricsAnalytics provideFolioMetricsAnalytics(DclOnBoardFolioModule instance, AppMetricsHelper appMetricsHelper) {
        return (FolioMetricsAnalytics) Preconditions.checkNotNullFromProvides(instance.provideFolioMetricsAnalytics(appMetricsHelper));
    }
}
