package com.go.disney.disneycruise.onboard.data.assemblyservice;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AssemblyServiceApiClient_Factory implements Factory<AssemblyServiceApiClient> {
    private final Provider<ConfigBaseProxy> configBaseProxyProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private AssemblyServiceApiClient_Factory(Provider<RemoteConfig> remoteConfigProvider, Provider<ConfigBaseProxy> configBaseProxyProvider, Provider<RetrofitHelper> retrofitHelperProvider, Provider<GuestData> guestDataProvider) {
        this.remoteConfigProvider = remoteConfigProvider;
        this.configBaseProxyProvider = configBaseProxyProvider;
        this.retrofitHelperProvider = retrofitHelperProvider;
        this.guestDataProvider = guestDataProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AssemblyServiceApiClient m1339get() {
        return newInstance((RemoteConfig) this.remoteConfigProvider.get(), (ConfigBaseProxy) this.configBaseProxyProvider.get(), (RetrofitHelper) this.retrofitHelperProvider.get(), (GuestData) this.guestDataProvider.get());
    }

    public static AssemblyServiceApiClient_Factory create(Provider<RemoteConfig> remoteConfigProvider, Provider<ConfigBaseProxy> configBaseProxyProvider, Provider<RetrofitHelper> retrofitHelperProvider, Provider<GuestData> guestDataProvider) {
        return new AssemblyServiceApiClient_Factory(remoteConfigProvider, configBaseProxyProvider, retrofitHelperProvider, guestDataProvider);
    }

    public static AssemblyServiceApiClient newInstance(RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy, RetrofitHelper retrofitHelper, GuestData guestData) {
        return new AssemblyServiceApiClient(remoteConfig, configBaseProxy, retrofitHelper, guestData);
    }
}
