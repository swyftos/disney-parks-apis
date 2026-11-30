package com.go.disney.disneycruise.onboard.legacyfolio.di;

import com.go.disney.disneycruise.onboard.legacyfolio.analytics.FolioMetricsAnalytics;
import com.go.disney.disneycruise.onboard.legacyfolio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioViewModelFactory;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardFolioModule_ProvideFolioViewModelFactoryFactory implements Factory<FolioViewModelFactory> {
    private final Provider<FolioMetricsAnalytics> folioMetricsAnalyticsProvider;
    private final Provider<FolioRepository> folioRepositoryProvider;
    private final DclOnBoardFolioModule module;
    private final Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider;

    private DclOnBoardFolioModule_ProvideFolioViewModelFactoryFactory(DclOnBoardFolioModule module, Provider<FolioRepository> folioRepositoryProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<FolioMetricsAnalytics> folioMetricsAnalyticsProvider) {
        this.module = module;
        this.folioRepositoryProvider = folioRepositoryProvider;
        this.shipConnectivityLiveDataProvider = shipConnectivityLiveDataProvider;
        this.folioMetricsAnalyticsProvider = folioMetricsAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public FolioViewModelFactory get() {
        return provideFolioViewModelFactory(this.module, this.folioRepositoryProvider.get(), this.shipConnectivityLiveDataProvider.get(), this.folioMetricsAnalyticsProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideFolioViewModelFactoryFactory create(DclOnBoardFolioModule module, Provider<FolioRepository> folioRepositoryProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<FolioMetricsAnalytics> folioMetricsAnalyticsProvider) {
        return new DclOnBoardFolioModule_ProvideFolioViewModelFactoryFactory(module, folioRepositoryProvider, shipConnectivityLiveDataProvider, folioMetricsAnalyticsProvider);
    }

    public static FolioViewModelFactory provideFolioViewModelFactory(DclOnBoardFolioModule instance, FolioRepository folioRepository, ShipConnectivityLiveData shipConnectivityLiveData, FolioMetricsAnalytics folioMetricsAnalytics) {
        return (FolioViewModelFactory) Preconditions.checkNotNullFromProvides(instance.provideFolioViewModelFactory(folioRepository, shipConnectivityLiveData, folioMetricsAnalytics));
    }
}
