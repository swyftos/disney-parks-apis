package com.disney.id.android.dagger;

import com.disney.id.android.services.LogGoService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class OneIDModule_ProvideLogGoServiceFactory implements Factory<LogGoService> {
    private final Provider<HttpUrl> httpUrlProvider;
    private final OneIDModule module;
    private final Provider<OkHttpClient> okHttpClientProvider;

    public OneIDModule_ProvideLogGoServiceFactory(OneIDModule oneIDModule, Provider<OkHttpClient> provider, Provider<HttpUrl> provider2) {
        this.module = oneIDModule;
        this.okHttpClientProvider = provider;
        this.httpUrlProvider = provider2;
    }

    @Override // javax.inject.Provider
    public LogGoService get() {
        return provideLogGoService(this.module, this.okHttpClientProvider.get(), this.httpUrlProvider.get());
    }

    public static OneIDModule_ProvideLogGoServiceFactory create(OneIDModule oneIDModule, Provider<OkHttpClient> provider, Provider<HttpUrl> provider2) {
        return new OneIDModule_ProvideLogGoServiceFactory(oneIDModule, provider, provider2);
    }

    public static LogGoService provideLogGoService(OneIDModule oneIDModule, OkHttpClient okHttpClient, HttpUrl httpUrl) {
        return (LogGoService) Preconditions.checkNotNullFromProvides(oneIDModule.provideLogGoService(okHttpClient, httpUrl));
    }
}
