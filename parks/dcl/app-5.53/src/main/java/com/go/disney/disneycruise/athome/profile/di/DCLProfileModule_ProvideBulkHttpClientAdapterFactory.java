package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.httpclient.BulkHttpApiClient;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BulkHttpApiClient m426get() {
        return provideBulkHttpClientAdapter(this.module, (OAuthApiClient) this.clientProvider.get(), (HttpApiClient) this.httpClientProvider.get(), (CommonsEnvironment) this.envProvider.get());
    }

    public static DCLProfileModule_ProvideBulkHttpClientAdapterFactory create(DCLProfileModule module, Provider<OAuthApiClient> clientProvider, Provider<HttpApiClient> httpClientProvider, Provider<CommonsEnvironment> envProvider) {
        return new DCLProfileModule_ProvideBulkHttpClientAdapterFactory(module, clientProvider, httpClientProvider, envProvider);
    }

    public static BulkHttpApiClient provideBulkHttpClientAdapter(DCLProfileModule instance, OAuthApiClient client, HttpApiClient httpClient, CommonsEnvironment env) {
        return (BulkHttpApiClient) Preconditions.checkNotNullFromProvides(instance.provideBulkHttpClientAdapter(client, httpClient, env));
    }
}
