package com.disney.id.android.dagger;

import com.disney.id.android.services.LogGoService;
import javax.inject.Provider;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class OneIDModule_ProvideLogGoServiceFactory implements e<LogGoService> {
    private final Provider<HttpUrl> httpUrlProvider;
    private final OneIDModule module;
    private final Provider<OkHttpClient> okHttpClientProvider;

    public OneIDModule_ProvideLogGoServiceFactory(OneIDModule oneIDModule, Provider<OkHttpClient> provider, Provider<HttpUrl> provider2) {
        this.module = oneIDModule;
        this.okHttpClientProvider = provider;
        this.httpUrlProvider = provider2;
    }

    public static OneIDModule_ProvideLogGoServiceFactory create(OneIDModule oneIDModule, Provider<OkHttpClient> provider, Provider<HttpUrl> provider2) {
        return new OneIDModule_ProvideLogGoServiceFactory(oneIDModule, provider, provider2);
    }

    public static LogGoService provideLogGoService(OneIDModule oneIDModule, OkHttpClient okHttpClient, HttpUrl httpUrl) {
        return (LogGoService) i.e(oneIDModule.provideLogGoService(okHttpClient, httpUrl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LogGoService m46get() {
        return provideLogGoService(this.module, (OkHttpClient) this.okHttpClientProvider.get(), (HttpUrl) this.httpUrlProvider.get());
    }
}
