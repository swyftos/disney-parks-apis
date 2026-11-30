package com.go.disney.disneycruise.di;

import android.content.Context;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.data.shipnetworkservice.ShipNetworkServiceApiClient;
import com.go.disney.disneycruise.network.RetrofitHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideNetworkVoyageServiceApiClientFactory implements Factory<ShipNetworkServiceApiClient> {
    private final Provider<Context> contextProvider;
    private final Provider<GuestData> guestDataProvider;
    private final DclCommonsModule module;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private DclCommonsModule_ProvideNetworkVoyageServiceApiClientFactory(DclCommonsModule dclCommonsModule, Provider<RetrofitHelper> provider, Provider<GuestData> provider2, Provider<Context> provider3) {
        this.module = dclCommonsModule;
        this.retrofitHelperProvider = provider;
        this.guestDataProvider = provider2;
        this.contextProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ShipNetworkServiceApiClient get() {
        return provideNetworkVoyageServiceApiClient(this.module, this.retrofitHelperProvider.get(), this.guestDataProvider.get(), this.contextProvider.get());
    }

    public static DclCommonsModule_ProvideNetworkVoyageServiceApiClientFactory create(DclCommonsModule dclCommonsModule, Provider<RetrofitHelper> provider, Provider<GuestData> provider2, Provider<Context> provider3) {
        return new DclCommonsModule_ProvideNetworkVoyageServiceApiClientFactory(dclCommonsModule, provider, provider2, provider3);
    }

    public static ShipNetworkServiceApiClient provideNetworkVoyageServiceApiClient(DclCommonsModule dclCommonsModule, RetrofitHelper retrofitHelper, GuestData guestData, Context context) {
        return (ShipNetworkServiceApiClient) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideNetworkVoyageServiceApiClient(retrofitHelper, guestData, context));
    }
}
