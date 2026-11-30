package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.xcontrol.XControlRegisterApiClient;
import com.go.disney.disneycruise.onboard.remote.xcontrol.XControlRegisterApiService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideXControlRegisterApiClientFactory implements Factory<XControlRegisterApiClient> {
    private final Provider<XControlRegisterApiService> apiServiceProvider;
    private final Provider<GuestData> guestDataProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DclOnBoardCommonsModule_ProvideXControlRegisterApiClientFactory(DclOnBoardCommonsModule module, Provider<XControlRegisterApiService> apiServiceProvider, Provider<GuestData> guestDataProvider, Provider<RemoteConfig> remoteConfigProvider) {
        this.module = module;
        this.apiServiceProvider = apiServiceProvider;
        this.guestDataProvider = guestDataProvider;
        this.remoteConfigProvider = remoteConfigProvider;
    }

    @Override // javax.inject.Provider
    public XControlRegisterApiClient get() {
        return provideXControlRegisterApiClient(this.module, this.apiServiceProvider.get(), this.guestDataProvider.get(), this.remoteConfigProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideXControlRegisterApiClientFactory create(DclOnBoardCommonsModule module, Provider<XControlRegisterApiService> apiServiceProvider, Provider<GuestData> guestDataProvider, Provider<RemoteConfig> remoteConfigProvider) {
        return new DclOnBoardCommonsModule_ProvideXControlRegisterApiClientFactory(module, apiServiceProvider, guestDataProvider, remoteConfigProvider);
    }

    public static XControlRegisterApiClient provideXControlRegisterApiClient(DclOnBoardCommonsModule instance, XControlRegisterApiService apiService, GuestData guestData, RemoteConfig remoteConfig) {
        return (XControlRegisterApiClient) Preconditions.checkNotNullFromProvides(instance.provideXControlRegisterApiClient(apiService, guestData, remoteConfig));
    }
}
