package com.go.disney.disneycruise.onboard.folio.ui.viewmodels;

import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FolioActivityViewModel_Factory implements Factory<FolioActivityViewModel> {
    private final Provider<FolioAnalytics> folioAnalyticsProvider;
    private final Provider<FolioRepository> repositoryProvider;

    private FolioActivityViewModel_Factory(Provider<FolioRepository> repositoryProvider, Provider<FolioAnalytics> folioAnalyticsProvider) {
        this.repositoryProvider = repositoryProvider;
        this.folioAnalyticsProvider = folioAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioActivityViewModel m1573get() {
        return newInstance((FolioRepository) this.repositoryProvider.get(), (FolioAnalytics) this.folioAnalyticsProvider.get());
    }

    public static FolioActivityViewModel_Factory create(Provider<FolioRepository> repositoryProvider, Provider<FolioAnalytics> folioAnalyticsProvider) {
        return new FolioActivityViewModel_Factory(repositoryProvider, folioAnalyticsProvider);
    }

    public static FolioActivityViewModel newInstance(FolioRepository repository, FolioAnalytics folioAnalytics) {
        return new FolioActivityViewModel(repository, folioAnalytics);
    }
}
