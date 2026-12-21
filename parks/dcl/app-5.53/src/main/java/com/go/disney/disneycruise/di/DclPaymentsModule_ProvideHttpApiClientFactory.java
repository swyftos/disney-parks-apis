package com.go.disney.disneycruise.di;

import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvideHttpApiClientFactory implements Factory<HttpApiClient> {
    private final Provider<HttpUrlConnectionClientAdapter> clientProvider;
    private final Provider<Decoder.GsonDecoder> decoderProvider;
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideHttpApiClientFactory(DclPaymentsModule dclPaymentsModule, Provider<HttpUrlConnectionClientAdapter> provider, Provider<Decoder.GsonDecoder> provider2) {
        this.module = dclPaymentsModule;
        this.clientProvider = provider;
        this.decoderProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HttpApiClient m1105get() {
        return provideHttpApiClient(this.module, (HttpUrlConnectionClientAdapter) this.clientProvider.get(), (Decoder.GsonDecoder) this.decoderProvider.get());
    }

    public static DclPaymentsModule_ProvideHttpApiClientFactory create(DclPaymentsModule dclPaymentsModule, Provider<HttpUrlConnectionClientAdapter> provider, Provider<Decoder.GsonDecoder> provider2) {
        return new DclPaymentsModule_ProvideHttpApiClientFactory(dclPaymentsModule, provider, provider2);
    }

    public static HttpApiClient provideHttpApiClient(DclPaymentsModule dclPaymentsModule, HttpUrlConnectionClientAdapter httpUrlConnectionClientAdapter, Decoder.GsonDecoder gsonDecoder) {
        return (HttpApiClient) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideHttpApiClient(httpUrlConnectionClientAdapter, gsonDecoder));
    }
}
