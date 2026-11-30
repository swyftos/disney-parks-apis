package com.go.disney.disneycruise.onboard.folio.ui.viewmodels;

import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FolioActivityViewModel_Factory implements Factory<FolioActivityViewModel> {
    private final Provider<FolioAnalytics> folioAnalyticsProvider;
    private final Provider<FolioRepository> repositoryProvider;

    private FolioActivityViewModel_Factory(Provider<FolioRepository> repositoryProvider, Provider<FolioAnalytics> folioAnalyticsProvider) {
        this.repositoryProvider = repositoryProvider;
        this.folioAnalyticsProvider = folioAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public FolioActivityViewModel get() {
        return newInstance(this.repositoryProvider.get(), this.folioAnalyticsProvider.get());
    }

    public static FolioActivityViewModel_Factory create(Provider<FolioRepository> repositoryProvider, Provider<FolioAnalytics> folioAnalyticsProvider) {
        return new FolioActivityViewModel_Factory(repositoryProvider, folioAnalyticsProvider);
    }

    public static FolioActivityViewModel newInstance(FolioRepository repository, FolioAnalytics folioAnalytics) {
        return new FolioActivityViewModel(repository, folioAnalytics);
    }
}
