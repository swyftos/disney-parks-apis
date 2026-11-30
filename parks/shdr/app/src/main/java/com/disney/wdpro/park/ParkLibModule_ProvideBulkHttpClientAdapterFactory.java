package com.disney.wdpro.park;

import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.httpclient.BulkHttpApiClient;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideBulkHttpClientAdapterFactory implements Factory {
    private final Provider<OAuthApiClient> clientProvider;
    private final Provider<CommonsEnvironment> envProvider;
    private final Provider<HttpApiClient> httpClientProvider;
    private final ParkLibModule module;

    public ParkLibModule_ProvideBulkHttpClientAdapterFactory(ParkLibModule parkLibModule, Provider<OAuthApiClient> provider, Provider<HttpApiClient> provider2, Provider<CommonsEnvironment> provider3) {
        this.module = parkLibModule;
        this.clientProvider = provider;
        this.httpClientProvider = provider2;
        this.envProvider = provider3;
    }

    public static ParkLibModule_ProvideBulkHttpClientAdapterFactory create(ParkLibModule parkLibModule, Provider<OAuthApiClient> provider, Provider<HttpApiClient> provider2, Provider<CommonsEnvironment> provider3) {
        return new ParkLibModule_ProvideBulkHttpClientAdapterFactory(parkLibModule, provider, provider2, provider3);
    }

    public static BulkHttpApiClient provideInstance(ParkLibModule parkLibModule, Provider<OAuthApiClient> provider, Provider<HttpApiClient> provider2, Provider<CommonsEnvironment> provider3) {
        return proxyProvideBulkHttpClientAdapter(parkLibModule, provider.get(), provider2.get(), provider3.get());
    }

    public static BulkHttpApiClient proxyProvideBulkHttpClientAdapter(ParkLibModule parkLibModule, OAuthApiClient oAuthApiClient, HttpApiClient httpApiClient, CommonsEnvironment commonsEnvironment) {
        return (BulkHttpApiClient) Preconditions.checkNotNull(parkLibModule.provideBulkHttpClientAdapter(oAuthApiClient, httpApiClient, commonsEnvironment), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public BulkHttpApiClient get() {
        return provideInstance(this.module, this.clientProvider, this.httpClientProvider, this.envProvider);
    }
}
