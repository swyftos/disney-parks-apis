package com.go.disney.disneycruise.onboard.remote.xcontrol;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class XControlRegisterApiClient_Factory implements Factory<XControlRegisterApiClient> {
    private final Provider<GuestData> guestDataProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<XControlRegisterApiService> serviceProvider;

    private XControlRegisterApiClient_Factory(Provider<XControlRegisterApiService> serviceProvider, Provider<GuestData> guestDataProvider, Provider<RemoteConfig> remoteConfigProvider) {
        this.serviceProvider = serviceProvider;
        this.guestDataProvider = guestDataProvider;
        this.remoteConfigProvider = remoteConfigProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public XControlRegisterApiClient m1627get() {
        return newInstance((XControlRegisterApiService) this.serviceProvider.get(), (GuestData) this.guestDataProvider.get(), (RemoteConfig) this.remoteConfigProvider.get());
    }

    public static XControlRegisterApiClient_Factory create(Provider<XControlRegisterApiService> serviceProvider, Provider<GuestData> guestDataProvider, Provider<RemoteConfig> remoteConfigProvider) {
        return new XControlRegisterApiClient_Factory(serviceProvider, guestDataProvider, remoteConfigProvider);
    }

    public static XControlRegisterApiClient newInstance(XControlRegisterApiService service, GuestData guestData, RemoteConfig remoteConfig) {
        return new XControlRegisterApiClient(service, guestData, remoteConfig);
    }
}
