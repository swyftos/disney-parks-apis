package com.disney.id.android.dependencyinjection;

import com.disney.id.android.network.FEETService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideFEETServiceFactory implements Factory<FEETService> {
    private final Provider<HttpUrl> httpUrlProvider;
    private final DIModule module;
    private final Provider<OkHttpClient> okHttpClientProvider;

    private DIModule_ProvideFEETServiceFactory(DIModule module, Provider<OkHttpClient> okHttpClientProvider, Provider<HttpUrl> httpUrlProvider) {
        this.module = module;
        this.okHttpClientProvider = okHttpClientProvider;
        this.httpUrlProvider = httpUrlProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FEETService m348get() {
        return provideFEETService(this.module, (OkHttpClient) this.okHttpClientProvider.get(), (HttpUrl) this.httpUrlProvider.get());
    }

    public static DIModule_ProvideFEETServiceFactory create(DIModule module, Provider<OkHttpClient> okHttpClientProvider, Provider<HttpUrl> httpUrlProvider) {
        return new DIModule_ProvideFEETServiceFactory(module, okHttpClientProvider, httpUrlProvider);
    }

    public static FEETService provideFEETService(DIModule instance, OkHttpClient okHttpClient, HttpUrl httpUrl) {
        return (FEETService) Preconditions.checkNotNullFromProvides(instance.provideFEETService(okHttpClient, httpUrl));
    }
}
