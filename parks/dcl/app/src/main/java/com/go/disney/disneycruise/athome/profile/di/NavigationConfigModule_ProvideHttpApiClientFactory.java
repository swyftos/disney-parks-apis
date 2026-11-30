package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationConfigModule_ProvideHttpApiClientFactory implements Factory<HttpApiClient> {
    private final Provider<Decoder> decoderProvider;

    private NavigationConfigModule_ProvideHttpApiClientFactory(Provider<Decoder> decoderProvider) {
        this.decoderProvider = decoderProvider;
    }

    @Override // javax.inject.Provider
    public HttpApiClient get() {
        return provideHttpApiClient(this.decoderProvider.get());
    }

    public static NavigationConfigModule_ProvideHttpApiClientFactory create(Provider<Decoder> decoderProvider) {
        return new NavigationConfigModule_ProvideHttpApiClientFactory(decoderProvider);
    }

    public static HttpApiClient provideHttpApiClient(Decoder decoder) {
        return (HttpApiClient) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideHttpApiClient(decoder));
    }
}
