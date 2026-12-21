package com.go.disney.disneycruise.onboard.folio.ui.overview;

import com.go.disney.disneycruise.onboard.folio.analytics.FolioMetricsAnalytics;
import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioAnalytics;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioOverviewViewModel m1560get() {
        return newInstance((FolioRepository) this.folioRepositoryProvider.get(), (FolioMetricsAnalytics) this.folioMetricsAnalyticsProvider.get(), (FolioAnalytics) this.folioAnalyticsProvider.get(), (ResourceProvider) this.resourceProvider.get());
    }

    public static FolioOverviewViewModel_Factory create(Provider<FolioRepository> folioRepositoryProvider, Provider<FolioMetricsAnalytics> folioMetricsAnalyticsProvider, Provider<FolioAnalytics> folioAnalyticsProvider, Provider<ResourceProvider> resourceProvider) {
        return new FolioOverviewViewModel_Factory(folioRepositoryProvider, folioMetricsAnalyticsProvider, folioAnalyticsProvider, resourceProvider);
    }

    public static FolioOverviewViewModel newInstance(FolioRepository folioRepository, FolioMetricsAnalytics folioMetricsAnalytics, FolioAnalytics folioAnalytics, ResourceProvider resourceProvider) {
        return new FolioOverviewViewModel(folioRepository, folioMetricsAnalytics, folioAnalytics, resourceProvider);
    }
}
