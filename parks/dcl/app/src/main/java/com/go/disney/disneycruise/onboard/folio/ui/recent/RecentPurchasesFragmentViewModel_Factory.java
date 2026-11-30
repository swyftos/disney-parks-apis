package com.go.disney.disneycruise.onboard.folio.ui.recent;

import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioAnalytics;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class RecentPurchasesFragmentViewModel_Factory implements Factory<RecentPurchasesFragmentViewModel> {
    private final Provider<FolioAnalytics> folioAnalyticsProvider;
    private final Provider<FolioRepository> folioRepositoryProvider;
    private final Provider<ResourceProvider> resourceProvider;

    private RecentPurchasesFragmentViewModel_Factory(Provider<ResourceProvider> resourceProvider, Provider<FolioRepository> folioRepositoryProvider, Provider<FolioAnalytics> folioAnalyticsProvider) {
        this.resourceProvider = resourceProvider;
        this.folioRepositoryProvider = folioRepositoryProvider;
        this.folioAnalyticsProvider = folioAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public RecentPurchasesFragmentViewModel get() {
        return newInstance(this.resourceProvider.get(), this.folioRepositoryProvider.get(), this.folioAnalyticsProvider.get());
    }

    public static RecentPurchasesFragmentViewModel_Factory create(Provider<ResourceProvider> resourceProvider, Provider<FolioRepository> folioRepositoryProvider, Provider<FolioAnalytics> folioAnalyticsProvider) {
        return new RecentPurchasesFragmentViewModel_Factory(resourceProvider, folioRepositoryProvider, folioAnalyticsProvider);
    }

    public static RecentPurchasesFragmentViewModel newInstance(ResourceProvider resourceProvider, FolioRepository folioRepository, FolioAnalytics folioAnalytics) {
        return new RecentPurchasesFragmentViewModel(resourceProvider, folioRepository, folioAnalytics);
    }
}
