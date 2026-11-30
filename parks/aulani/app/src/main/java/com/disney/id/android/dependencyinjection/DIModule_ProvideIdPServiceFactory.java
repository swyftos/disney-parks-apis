package com.disney.id.android.dependencyinjection;

import com.disney.id.android.network.IdentityProviderService;
import com.google.gson.Gson;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideIdPServiceFactory implements Factory<IdentityProviderService> {
    private final Provider<String> baseUrlProvider;
    private final Provider<Gson> gsonProvider;
    private final DIModule module;
    private final Provider<OkHttpClient> okHttpClientProvider;

    private DIModule_ProvideIdPServiceFactory(DIModule module, Provider<OkHttpClient> okHttpClientProvider, Provider<String> baseUrlProvider, Provider<Gson> gsonProvider) {
        this.module = module;
        this.okHttpClientProvider = okHttpClientProvider;
        this.baseUrlProvider = baseUrlProvider;
        this.gsonProvider = gsonProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IdentityProviderService m353get() {
        return provideIdPService(this.module, (OkHttpClient) this.okHttpClientProvider.get(), (String) this.baseUrlProvider.get(), (Gson) this.gsonProvider.get());
    }

    public static DIModule_ProvideIdPServiceFactory create(DIModule module, Provider<OkHttpClient> okHttpClientProvider, Provider<String> baseUrlProvider, Provider<Gson> gsonProvider) {
        return new DIModule_ProvideIdPServiceFactory(module, okHttpClientProvider, baseUrlProvider, gsonProvider);
    }

    public static IdentityProviderService provideIdPService(DIModule instance, OkHttpClient okHttpClient, String baseUrl, Gson gson) {
        return (IdentityProviderService) Preconditions.checkNotNullFromProvides(instance.provideIdPService(okHttpClient, baseUrl, gson));
    }
}
