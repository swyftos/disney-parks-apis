package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.viewmodel;

import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.DisneyPortMapRepository;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DisneyPortMapViewModelFactory_Factory implements Factory<DisneyPortMapViewModelFactory> {
    private final Provider<RefreshSchedulerLiveData> refreshSchedulerLiveDataProvider;
    private final Provider<DisneyPortMapRepository> repositoryProvider;
    private final Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider;

    private DisneyPortMapViewModelFactory_Factory(Provider<DisneyPortMapRepository> repositoryProvider, Provider<RefreshSchedulerLiveData> refreshSchedulerLiveDataProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider) {
        this.repositoryProvider = repositoryProvider;
        this.refreshSchedulerLiveDataProvider = refreshSchedulerLiveDataProvider;
        this.shipConnectivityLiveDataProvider = shipConnectivityLiveDataProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyPortMapViewModelFactory m1296get() {
        return newInstance((DisneyPortMapRepository) this.repositoryProvider.get(), (RefreshSchedulerLiveData) this.refreshSchedulerLiveDataProvider.get(), (ShipConnectivityLiveData) this.shipConnectivityLiveDataProvider.get());
    }

    public static DisneyPortMapViewModelFactory_Factory create(Provider<DisneyPortMapRepository> repositoryProvider, Provider<RefreshSchedulerLiveData> refreshSchedulerLiveDataProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider) {
        return new DisneyPortMapViewModelFactory_Factory(repositoryProvider, refreshSchedulerLiveDataProvider, shipConnectivityLiveDataProvider);
    }

    public static DisneyPortMapViewModelFactory newInstance(DisneyPortMapRepository repository, RefreshSchedulerLiveData refreshSchedulerLiveData, ShipConnectivityLiveData shipConnectivityLiveData) {
        return new DisneyPortMapViewModelFactory(repository, refreshSchedulerLiveData, shipConnectivityLiveData);
    }
}
