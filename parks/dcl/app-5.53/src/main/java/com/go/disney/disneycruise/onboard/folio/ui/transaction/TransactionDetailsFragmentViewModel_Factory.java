package com.go.disney.disneycruise.onboard.folio.ui.transaction;

import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioAnalytics;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class TransactionDetailsFragmentViewModel_Factory implements Factory<TransactionDetailsFragmentViewModel> {
    private final Provider<FolioAnalytics> folioAnalyticsProvider;
    private final Provider<FolioRepository> folioRepositoryProvider;
    private final Provider<NewRelicAnalyticsHelper> newRelicAnalyticsHelperProvider;
    private final Provider<ResourceProvider> resourceProvider;

    private TransactionDetailsFragmentViewModel_Factory(Provider<ResourceProvider> resourceProvider, Provider<FolioRepository> folioRepositoryProvider, Provider<FolioAnalytics> folioAnalyticsProvider, Provider<NewRelicAnalyticsHelper> newRelicAnalyticsHelperProvider) {
        this.resourceProvider = resourceProvider;
        this.folioRepositoryProvider = folioRepositoryProvider;
        this.folioAnalyticsProvider = folioAnalyticsProvider;
        this.newRelicAnalyticsHelperProvider = newRelicAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TransactionDetailsFragmentViewModel m1571get() {
        return newInstance((ResourceProvider) this.resourceProvider.get(), (FolioRepository) this.folioRepositoryProvider.get(), (FolioAnalytics) this.folioAnalyticsProvider.get(), (NewRelicAnalyticsHelper) this.newRelicAnalyticsHelperProvider.get());
    }

    public static TransactionDetailsFragmentViewModel_Factory create(Provider<ResourceProvider> resourceProvider, Provider<FolioRepository> folioRepositoryProvider, Provider<FolioAnalytics> folioAnalyticsProvider, Provider<NewRelicAnalyticsHelper> newRelicAnalyticsHelperProvider) {
        return new TransactionDetailsFragmentViewModel_Factory(resourceProvider, folioRepositoryProvider, folioAnalyticsProvider, newRelicAnalyticsHelperProvider);
    }

    public static TransactionDetailsFragmentViewModel newInstance(ResourceProvider resourceProvider, FolioRepository folioRepository, FolioAnalytics folioAnalytics, NewRelicAnalyticsHelper newRelicAnalyticsHelper) {
        return new TransactionDetailsFragmentViewModel(resourceProvider, folioRepository, folioAnalytics, newRelicAnalyticsHelper);
    }
}
