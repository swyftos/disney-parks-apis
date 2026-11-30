package com.go.disney.disneycruise.onboard.folio.ui.foliotab;

import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FolioTabViewModel_Factory implements Factory<FolioTabViewModel> {
    private final Provider<FolioAnalytics> folioAnalyticsProvider;
    private final Provider<FolioRepository> folioRepositoryProvider;

    private FolioTabViewModel_Factory(Provider<FolioRepository> folioRepositoryProvider, Provider<FolioAnalytics> folioAnalyticsProvider) {
        this.folioRepositoryProvider = folioRepositoryProvider;
        this.folioAnalyticsProvider = folioAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public FolioTabViewModel get() {
        return newInstance(this.folioRepositoryProvider.get(), this.folioAnalyticsProvider.get());
    }

    public static FolioTabViewModel_Factory create(Provider<FolioRepository> folioRepositoryProvider, Provider<FolioAnalytics> folioAnalyticsProvider) {
        return new FolioTabViewModel_Factory(folioRepositoryProvider, folioAnalyticsProvider);
    }

    public static FolioTabViewModel newInstance(FolioRepository folioRepository, FolioAnalytics folioAnalytics) {
        return new FolioTabViewModel(folioRepository, folioAnalytics);
    }
}
