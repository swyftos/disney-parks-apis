package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.data.repository.ShipNetworkServiceRepository;
import com.go.disney.disneycruise.data.shipnetworkservice.ShipNetworkServiceApiClient;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideShipNetworkServiceRepositoryFactory implements Factory<ShipNetworkServiceRepository> {
    private final DclCommonsModule module;
    private final Provider<ShipNetworkServiceApiClient> shipNetworkServiceApiClientProvider;

    private DclCommonsModule_ProvideShipNetworkServiceRepositoryFactory(DclCommonsModule dclCommonsModule, Provider<ShipNetworkServiceApiClient> provider) {
        this.module = dclCommonsModule;
        this.shipNetworkServiceApiClientProvider = provider;
    }

    @Override // javax.inject.Provider
    public ShipNetworkServiceRepository get() {
        return provideShipNetworkServiceRepository(this.module, this.shipNetworkServiceApiClientProvider.get());
    }

    public static DclCommonsModule_ProvideShipNetworkServiceRepositoryFactory create(DclCommonsModule dclCommonsModule, Provider<ShipNetworkServiceApiClient> provider) {
        return new DclCommonsModule_ProvideShipNetworkServiceRepositoryFactory(dclCommonsModule, provider);
    }

    public static ShipNetworkServiceRepository provideShipNetworkServiceRepository(DclCommonsModule dclCommonsModule, ShipNetworkServiceApiClient shipNetworkServiceApiClient) {
        return (ShipNetworkServiceRepository) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideShipNetworkServiceRepository(shipNetworkServiceApiClient));
    }
}
