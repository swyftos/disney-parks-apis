package com.go.disney.disneycruise.onboard.folio.ui.overview;

import com.go.disney.disneycruise.onboard.folio.analytics.FolioMetricsAnalytics;
import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioAnalytics;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FolioOverviewViewModel_Factory implements Factory<FolioOverviewViewModel> {
    private final Provider<FolioAnalytics> folioAnalyticsProvider;
    private final Provider<FolioMetricsAnalytics> folioMetricsAnalyticsProvider;
    private final Provider<FolioRepository> folioRepositoryProvider;
    private final Provider<ResourceProvider> resourceProvider;

    private FolioOverviewViewModel_Factory(Provider<FolioRepository> folioRepositoryProvider, Provider<FolioMetricsAnalytics> folioMetricsAnalyticsProvider, Provider<FolioAnalytics> folioAnalyticsProvider, Provider<ResourceProvider> resourceProvider) {
        this.folioRepositoryProvider = folioRepositoryProvider;
        this.folioMetricsAnalyticsProvider = folioMetricsAnalyticsProvider;
        this.folioAnalyticsProvider = folioAnalyticsProvider;
        this.resourceProvider = resourceProvider;
    }

    @Override // javax.inject.Provider
    public FolioOverviewViewModel get() {
        return newInstance(this.folioRepositoryProvider.get(), this.folioMetricsAnalyticsProvider.get(), this.folioAnalyticsProvider.get(), this.resourceProvider.get());
    }

    public static FolioOverviewViewModel_Factory create(Provider<FolioRepository> folioRepositoryProvider, Provider<FolioMetricsAnalytics> folioMetricsAnalyticsProvider, Provider<FolioAnalytics> folioAnalyticsProvider, Provider<ResourceProvider> resourceProvider) {
        return new FolioOverviewViewModel_Factory(folioRepositoryProvider, folioMetricsAnalyticsProvider, folioAnalyticsProvider, resourceProvider);
    }

    public static FolioOverviewViewModel newInstance(FolioRepository folioRepository, FolioMetricsAnalytics folioMetricsAnalytics, FolioAnalytics folioAnalytics, ResourceProvider resourceProvider) {
        return new FolioOverviewViewModel(folioRepository, folioMetricsAnalytics, folioAnalytics, resourceProvider);
    }
}
