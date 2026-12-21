package com.go.disney.disneycruise.di;

import android.content.Context;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.data.shipnetworkservice.ShipNetworkServiceApiClient;
import com.go.disney.disneycruise.network.RetrofitHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ShipNetworkServiceApiClient m1081get() {
        return provideNetworkVoyageServiceApiClient(this.module, (RetrofitHelper) this.retrofitHelperProvider.get(), (GuestData) this.guestDataProvider.get(), (Context) this.contextProvider.get());
    }

    public static DclCommonsModule_ProvideNetworkVoyageServiceApiClientFactory create(DclCommonsModule dclCommonsModule, Provider<RetrofitHelper> provider, Provider<GuestData> provider2, Provider<Context> provider3) {
        return new DclCommonsModule_ProvideNetworkVoyageServiceApiClientFactory(dclCommonsModule, provider, provider2, provider3);
    }

    public static ShipNetworkServiceApiClient provideNetworkVoyageServiceApiClient(DclCommonsModule dclCommonsModule, RetrofitHelper retrofitHelper, GuestData guestData, Context context) {
        return (ShipNetworkServiceApiClient) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideNetworkVoyageServiceApiClient(retrofitHelper, guestData, context));
    }
}
