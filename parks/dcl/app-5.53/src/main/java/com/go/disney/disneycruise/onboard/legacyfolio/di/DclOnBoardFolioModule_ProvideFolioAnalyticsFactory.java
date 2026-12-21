package com.go.disney.disneycruise.onboard.legacyfolio.di;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.legacyfolio.data.analytics.FolioAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardFolioModule_ProvideFolioAnalyticsFactory implements Factory<FolioAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final DclOnBoardFolioModule module;

    private DclOnBoardFolioModule_ProvideFolioAnalyticsFactory(DclOnBoardFolioModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioAnalytics m1585get() {
        return provideFolioAnalytics(this.module, (DclOnBoardAnalyticsHelper) this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideFolioAnalyticsFactory create(DclOnBoardFolioModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new DclOnBoardFolioModule_ProvideFolioAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static FolioAnalytics provideFolioAnalytics(DclOnBoardFolioModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (FolioAnalytics) Preconditions.checkNotNullFromProvides(instance.provideFolioAnalytics(dclOnBoardAnalyticsHelper));
    }
}
