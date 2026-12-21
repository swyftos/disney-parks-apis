package com.go.disney.disneycruise.onboard.folio.ui.recent;

import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioAnalytics;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class RecentPurchasesFragmentViewModel_Factory implements Factory<RecentPurchasesFragmentViewModel> {
    private final Provider<FolioAnalytics> folioAnalyticsProvider;
    private final Provider<FolioRepository> folioRepositoryProvider;
    private final Provider<ResourceProvider> resourceProvider;

    private RecentPurchasesFragmentViewModel_Factory(Provider<ResourceProvider> resourceProvider, Provider<FolioRepository> folioRepositoryProvider, Provider<FolioAnalytics> folioAnalyticsProvider) {
        this.resourceProvider = resourceProvider;
        this.folioRepositoryProvider = folioRepositoryProvider;
        this.folioAnalyticsProvider = folioAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecentPurchasesFragmentViewModel m1563get() {
        return newInstance((ResourceProvider) this.resourceProvider.get(), (FolioRepository) this.folioRepositoryProvider.get(), (FolioAnalytics) this.folioAnalyticsProvider.get());
    }

    public static RecentPurchasesFragmentViewModel_Factory create(Provider<ResourceProvider> resourceProvider, Provider<FolioRepository> folioRepositoryProvider, Provider<FolioAnalytics> folioAnalyticsProvider) {
        return new RecentPurchasesFragmentViewModel_Factory(resourceProvider, folioRepositoryProvider, folioAnalyticsProvider);
    }

    public static RecentPurchasesFragmentViewModel newInstance(ResourceProvider resourceProvider, FolioRepository folioRepository, FolioAnalytics folioAnalytics) {
        return new RecentPurchasesFragmentViewModel(resourceProvider, folioRepository, folioAnalytics);
    }
}
