package com.go.disney.disneycruise.onboard.legacyfolio.di;

import com.go.disney.disneycruise.onboard.legacyfolio.analytics.FolioMetricsAnalytics;
import com.go.disney.disneycruise.onboard.legacyfolio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioViewModelFactory;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioViewModelFactory m1589get() {
        return provideFolioViewModelFactory(this.module, (FolioRepository) this.folioRepositoryProvider.get(), (ShipConnectivityLiveData) this.shipConnectivityLiveDataProvider.get(), (FolioMetricsAnalytics) this.folioMetricsAnalyticsProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideFolioViewModelFactoryFactory create(DclOnBoardFolioModule module, Provider<FolioRepository> folioRepositoryProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider, Provider<FolioMetricsAnalytics> folioMetricsAnalyticsProvider) {
        return new DclOnBoardFolioModule_ProvideFolioViewModelFactoryFactory(module, folioRepositoryProvider, shipConnectivityLiveDataProvider, folioMetricsAnalyticsProvider);
    }

    public static FolioViewModelFactory provideFolioViewModelFactory(DclOnBoardFolioModule instance, FolioRepository folioRepository, ShipConnectivityLiveData shipConnectivityLiveData, FolioMetricsAnalytics folioMetricsAnalytics) {
        return (FolioViewModelFactory) Preconditions.checkNotNullFromProvides(instance.provideFolioViewModelFactory(folioRepository, shipConnectivityLiveData, folioMetricsAnalytics));
    }
}
