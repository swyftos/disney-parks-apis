package com.go.disney.disneycruise.onboard.remote.xcontrol;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class XControlRegisterApiClient_Factory implements Factory<XControlRegisterApiClient> {
    private final Provider<GuestData> guestDataProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<XControlRegisterApiService> serviceProvider;

    private XControlRegisterApiClient_Factory(Provider<XControlRegisterApiService> serviceProvider, Provider<GuestData> guestDataProvider, Provider<RemoteConfig> remoteConfigProvider) {
        this.serviceProvider = serviceProvider;
        this.guestDataProvider = guestDataProvider;
        this.remoteConfigProvider = remoteConfigProvider;
    }

    @Override // javax.inject.Provider
    public XControlRegisterApiClient get() {
        return newInstance(this.serviceProvider.get(), this.guestDataProvider.get(), this.remoteConfigProvider.get());
    }

    public static XControlRegisterApiClient_Factory create(Provider<XControlRegisterApiService> serviceProvider, Provider<GuestData> guestDataProvider, Provider<RemoteConfig> remoteConfigProvider) {
        return new XControlRegisterApiClient_Factory(serviceProvider, guestDataProvider, remoteConfigProvider);
    }

    public static XControlRegisterApiClient newInstance(XControlRegisterApiService service, GuestData guestData, RemoteConfig remoteConfig) {
        return new XControlRegisterApiClient(service, guestData, remoteConfig);
    }
}
