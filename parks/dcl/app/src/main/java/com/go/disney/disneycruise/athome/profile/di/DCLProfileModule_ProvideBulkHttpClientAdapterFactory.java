package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.httpclient.BulkHttpApiClient;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideBulkHttpClientAdapterFactory implements Factory<BulkHttpApiClient> {
    private final Provider<OAuthApiClient> clientProvider;
    private final Provider<CommonsEnvironment> envProvider;
    private final Provider<HttpApiClient> httpClientProvider;
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideBulkHttpClientAdapterFactory(DCLProfileModule module, Provider<OAuthApiClient> clientProvider, Provider<HttpApiClient> httpClientProvider, Provider<CommonsEnvironment> envProvider) {
        this.module = module;
        this.clientProvider = clientProvider;
        this.httpClientProvider = httpClientProvider;
        this.envProvider = envProvider;
    }

    @Override // javax.inject.Provider
    public BulkHttpApiClient get() {
        return provideBulkHttpClientAdapter(this.module, this.clientProvider.get(), this.httpClientProvider.get(), this.envProvider.get());
    }

    public static DCLProfileModule_ProvideBulkHttpClientAdapterFactory create(DCLProfileModule module, Provider<OAuthApiClient> clientProvider, Provider<HttpApiClient> httpClientProvider, Provider<CommonsEnvironment> envProvider) {
        return new DCLProfileModule_ProvideBulkHttpClientAdapterFactory(module, clientProvider, httpClientProvider, envProvider);
    }

    public static BulkHttpApiClient provideBulkHttpClientAdapter(DCLProfileModule instance, OAuthApiClient client, HttpApiClient httpClient, CommonsEnvironment env) {
        return (BulkHttpApiClient) Preconditions.checkNotNullFromProvides(instance.provideBulkHttpClientAdapter(client, httpClient, env));
    }
}
