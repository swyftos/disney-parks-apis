package com.go.disney.disneycruise.onboard.legacyfolio.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.legacyfolio.data.analytics.FolioAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardFolioModule_ProvideFolioAnalyticsFactory implements Factory<FolioAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardFolioModule module;

    private DclOnBoardFolioModule_ProvideFolioAnalyticsFactory(DclOnBoardFolioModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public FolioAnalytics get() {
        return provideFolioAnalytics(this.module, this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideFolioAnalyticsFactory create(DclOnBoardFolioModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardFolioModule_ProvideFolioAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static FolioAnalytics provideFolioAnalytics(DclOnBoardFolioModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (FolioAnalytics) Preconditions.checkNotNullFromProvides(instance.provideFolioAnalytics(dclOnBoardAnalyticsHelper));
    }
}
