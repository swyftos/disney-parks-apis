package com.go.disney.disneycruise.onboard.folio.ui.foliotab;

import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FolioTabViewModel_Factory implements Factory<FolioTabViewModel> {
    private final Provider<FolioAnalytics> folioAnalyticsProvider;
    private final Provider<FolioRepository> folioRepositoryProvider;

    private FolioTabViewModel_Factory(Provider<FolioRepository> folioRepositoryProvider, Provider<FolioAnalytics> folioAnalyticsProvider) {
        this.folioRepositoryProvider = folioRepositoryProvider;
        this.folioAnalyticsProvider = folioAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioTabViewModel m1558get() {
        return newInstance((FolioRepository) this.folioRepositoryProvider.get(), (FolioAnalytics) this.folioAnalyticsProvider.get());
    }

    public static FolioTabViewModel_Factory create(Provider<FolioRepository> folioRepositoryProvider, Provider<FolioAnalytics> folioAnalyticsProvider) {
        return new FolioTabViewModel_Factory(folioRepositoryProvider, folioAnalyticsProvider);
    }

    public static FolioTabViewModel newInstance(FolioRepository folioRepository, FolioAnalytics folioAnalytics) {
        return new FolioTabViewModel(folioRepository, folioAnalytics);
    }
}
