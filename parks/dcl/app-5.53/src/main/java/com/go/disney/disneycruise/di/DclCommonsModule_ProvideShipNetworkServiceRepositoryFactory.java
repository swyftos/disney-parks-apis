package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.data.repository.ShipNetworkServiceRepository;
import com.go.disney.disneycruise.data.shipnetworkservice.ShipNetworkServiceApiClient;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideShipNetworkServiceRepositoryFactory implements Factory<ShipNetworkServiceRepository> {
    private final DclCommonsModule module;
    private final Provider<ShipNetworkServiceApiClient> shipNetworkServiceApiClientProvider;

    private DclCommonsModule_ProvideShipNetworkServiceRepositoryFactory(DclCommonsModule dclCommonsModule, Provider<ShipNetworkServiceApiClient> provider) {
        this.module = dclCommonsModule;
        this.shipNetworkServiceApiClientProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ShipNetworkServiceRepository m1089get() {
        return provideShipNetworkServiceRepository(this.module, (ShipNetworkServiceApiClient) this.shipNetworkServiceApiClientProvider.get());
    }

    public static DclCommonsModule_ProvideShipNetworkServiceRepositoryFactory create(DclCommonsModule dclCommonsModule, Provider<ShipNetworkServiceApiClient> provider) {
        return new DclCommonsModule_ProvideShipNetworkServiceRepositoryFactory(dclCommonsModule, provider);
    }

    public static ShipNetworkServiceRepository provideShipNetworkServiceRepository(DclCommonsModule dclCommonsModule, ShipNetworkServiceApiClient shipNetworkServiceApiClient) {
        return (ShipNetworkServiceRepository) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideShipNetworkServiceRepository(shipNetworkServiceApiClient));
    }
}
