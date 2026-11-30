package com.go.disney.disneycruise.di;

import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclPaymentsModule_ProvideHttpApiClientFactory implements Factory<HttpApiClient> {
    private final Provider<HttpUrlConnectionClientAdapter> clientProvider;
    private final Provider<Decoder.GsonDecoder> decoderProvider;
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideHttpApiClientFactory(DclPaymentsModule dclPaymentsModule, Provider<HttpUrlConnectionClientAdapter> provider, Provider<Decoder.GsonDecoder> provider2) {
        this.module = dclPaymentsModule;
        this.clientProvider = provider;
        this.decoderProvider = provider2;
    }

    @Override // javax.inject.Provider
    public HttpApiClient get() {
        return provideHttpApiClient(this.module, this.clientProvider.get(), this.decoderProvider.get());
    }

    public static DclPaymentsModule_ProvideHttpApiClientFactory create(DclPaymentsModule dclPaymentsModule, Provider<HttpUrlConnectionClientAdapter> provider, Provider<Decoder.GsonDecoder> provider2) {
        return new DclPaymentsModule_ProvideHttpApiClientFactory(dclPaymentsModule, provider, provider2);
    }

    public static HttpApiClient provideHttpApiClient(DclPaymentsModule dclPaymentsModule, HttpUrlConnectionClientAdapter httpUrlConnectionClientAdapter, Decoder.GsonDecoder gsonDecoder) {
        return (HttpApiClient) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideHttpApiClient(httpUrlConnectionClientAdapter, gsonDecoder));
    }
}
