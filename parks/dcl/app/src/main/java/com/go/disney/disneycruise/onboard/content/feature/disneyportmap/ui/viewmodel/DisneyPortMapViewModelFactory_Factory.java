package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.viewmodel;

import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.DisneyPortMapRepository;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DisneyPortMapViewModelFactory_Factory implements Factory<DisneyPortMapViewModelFactory> {
    private final Provider<RefreshSchedulerLiveData> refreshSchedulerLiveDataProvider;
    private final Provider<DisneyPortMapRepository> repositoryProvider;
    private final Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider;

    private DisneyPortMapViewModelFactory_Factory(Provider<DisneyPortMapRepository> repositoryProvider, Provider<RefreshSchedulerLiveData> refreshSchedulerLiveDataProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider) {
        this.repositoryProvider = repositoryProvider;
        this.refreshSchedulerLiveDataProvider = refreshSchedulerLiveDataProvider;
        this.shipConnectivityLiveDataProvider = shipConnectivityLiveDataProvider;
    }

    @Override // javax.inject.Provider
    public DisneyPortMapViewModelFactory get() {
        return newInstance(this.repositoryProvider.get(), this.refreshSchedulerLiveDataProvider.get(), this.shipConnectivityLiveDataProvider.get());
    }

    public static DisneyPortMapViewModelFactory_Factory create(Provider<DisneyPortMapRepository> repositoryProvider, Provider<RefreshSchedulerLiveData> refreshSchedulerLiveDataProvider, Provider<ShipConnectivityLiveData> shipConnectivityLiveDataProvider) {
        return new DisneyPortMapViewModelFactory_Factory(repositoryProvider, refreshSchedulerLiveDataProvider, shipConnectivityLiveDataProvider);
    }

    public static DisneyPortMapViewModelFactory newInstance(DisneyPortMapRepository repository, RefreshSchedulerLiveData refreshSchedulerLiveData, ShipConnectivityLiveData shipConnectivityLiveData) {
        return new DisneyPortMapViewModelFactory(repository, refreshSchedulerLiveData, shipConnectivityLiveData);
    }
}
