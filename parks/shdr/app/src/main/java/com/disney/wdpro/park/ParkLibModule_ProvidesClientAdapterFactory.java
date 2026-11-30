package com.disney.wdpro.park;

import com.disney.wdpro.httpclient.HttpClientAdapter;
import com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvidesClientAdapterFactory implements Factory {
    private final Provider<HttpUrlConnectionClientAdapter> adapterProvider;
    private final ParkLibModule module;

    public ParkLibModule_ProvidesClientAdapterFactory(ParkLibModule parkLibModule, Provider<HttpUrlConnectionClientAdapter> provider) {
        this.module = parkLibModule;
        this.adapterProvider = provider;
    }

    public static ParkLibModule_ProvidesClientAdapterFactory create(ParkLibModule parkLibModule, Provider<HttpUrlConnectionClientAdapter> provider) {
        return new ParkLibModule_ProvidesClientAdapterFactory(parkLibModule, provider);
    }

    public static HttpClientAdapter provideInstance(ParkLibModule parkLibModule, Provider<HttpUrlConnectionClientAdapter> provider) {
        return proxyProvidesClientAdapter(parkLibModule, provider.get());
    }

    public static HttpClientAdapter proxyProvidesClientAdapter(ParkLibModule parkLibModule, HttpUrlConnectionClientAdapter httpUrlConnectionClientAdapter) {
        return (HttpClientAdapter) Preconditions.checkNotNull(parkLibModule.providesClientAdapter(httpUrlConnectionClientAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public HttpClientAdapter get() {
        return provideInstance(this.module, this.adapterProvider);
    }
}
