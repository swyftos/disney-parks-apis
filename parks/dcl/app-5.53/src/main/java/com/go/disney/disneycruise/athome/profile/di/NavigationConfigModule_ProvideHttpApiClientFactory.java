package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NavigationConfigModule_ProvideHttpApiClientFactory implements Factory<HttpApiClient> {
    private final Provider<Decoder> decoderProvider;

    private NavigationConfigModule_ProvideHttpApiClientFactory(Provider<Decoder> decoderProvider) {
        this.decoderProvider = decoderProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HttpApiClient m452get() {
        return provideHttpApiClient((Decoder) this.decoderProvider.get());
    }

    public static NavigationConfigModule_ProvideHttpApiClientFactory create(Provider<Decoder> decoderProvider) {
        return new NavigationConfigModule_ProvideHttpApiClientFactory(decoderProvider);
    }

    public static HttpApiClient provideHttpApiClient(Decoder decoder) {
        return (HttpApiClient) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideHttpApiClient(decoder));
    }
}
