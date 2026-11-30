package com.go.disney.disneycruise.onboard.pin.data;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.pin.data.remote.PinRemoteDataSource;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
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

    @Override // javax.inject.Provider
    public PinRepository get() {
        return newInstance(this.guestDataProvider.get(), this.parkAppConfigurationProvider.get(), this.remoteConfigProvider.get(), this.pinRemoteDataSourceProvider.get(), this.assemblyServiceApiClientProvider.get(), this.dclApplicationGlobalActionListenerProvider.get());
    }

    public static PinRepository_Factory create(Provider<GuestData> provider, Provider<ParkAppConfiguration> provider2, Provider<RemoteConfig> provider3, Provider<PinRemoteDataSource> provider4, Provider<AssemblyServiceApiClient> provider5, Provider<DclApplicationGlobalActionListener> provider6) {
        return new PinRepository_Factory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static PinRepository newInstance(GuestData guestData, ParkAppConfiguration parkAppConfiguration, RemoteConfig remoteConfig, PinRemoteDataSource pinRemoteDataSource, AssemblyServiceApiClient assemblyServiceApiClient, DclApplicationGlobalActionListener dclApplicationGlobalActionListener) {
        return new PinRepository(guestData, parkAppConfiguration, remoteConfig, pinRemoteDataSource, assemblyServiceApiClient, dclApplicationGlobalActionListener);
    }
}
