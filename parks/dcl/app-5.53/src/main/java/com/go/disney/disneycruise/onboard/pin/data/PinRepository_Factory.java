package com.go.disney.disneycruise.onboard.pin.data;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.pin.data.remote.PinRemoteDataSource;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PinRepository_Factory implements Factory<PinRepository> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;
    private final Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<PinRemoteDataSource> pinRemoteDataSourceProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private PinRepository_Factory(Provider<GuestData> provider, Provider<ParkAppConfiguration> provider2, Provider<RemoteConfig> provider3, Provider<PinRemoteDataSource> provider4, Provider<AssemblyServiceApiClient> provider5, Provider<DclApplicationGlobalActionListener> provider6) {
        this.guestDataProvider = provider;
        this.parkAppConfigurationProvider = provider2;
        this.remoteConfigProvider = provider3;
        this.pinRemoteDataSourceProvider = provider4;
        this.assemblyServiceApiClientProvider = provider5;
        this.dclApplicationGlobalActionListenerProvider = provider6;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PinRepository m1597get() {
        return newInstance((GuestData) this.guestDataProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get(), (RemoteConfig) this.remoteConfigProvider.get(), (PinRemoteDataSource) this.pinRemoteDataSourceProvider.get(), (AssemblyServiceApiClient) this.assemblyServiceApiClientProvider.get(), (DclApplicationGlobalActionListener) this.dclApplicationGlobalActionListenerProvider.get());
    }

    public static PinRepository_Factory create(Provider<GuestData> provider, Provider<ParkAppConfiguration> provider2, Provider<RemoteConfig> provider3, Provider<PinRemoteDataSource> provider4, Provider<AssemblyServiceApiClient> provider5, Provider<DclApplicationGlobalActionListener> provider6) {
        return new PinRepository_Factory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static PinRepository newInstance(GuestData guestData, ParkAppConfiguration parkAppConfiguration, RemoteConfig remoteConfig, PinRemoteDataSource pinRemoteDataSource, AssemblyServiceApiClient assemblyServiceApiClient, DclApplicationGlobalActionListener dclApplicationGlobalActionListener) {
        return new PinRepository(guestData, parkAppConfiguration, remoteConfig, pinRemoteDataSource, assemblyServiceApiClient, dclApplicationGlobalActionListener);
    }
}
