package com.disney.id.android.dependencyinjection;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideOPOkHttpClientFactory implements Factory<OkHttpClient> {
    private final Provider<Context> appContextProvider;
    private final DIModule module;

    private DIModule_ProvideOPOkHttpClientFactory(DIModule module, Provider<Context> appContextProvider) {
        this.module = module;
        this.appContextProvider = appContextProvider;
    }

    public OkHttpClient get() {
        return provideOPOkHttpClient(this.module, (Context) this.appContextProvider.get());
    }

    public static DIModule_ProvideOPOkHttpClientFactory create(DIModule module, Provider<Context> appContextProvider) {
        return new DIModule_ProvideOPOkHttpClientFactory(module, appContextProvider);
    }

    public static OkHttpClient provideOPOkHttpClient(DIModule instance, Context appContext) {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(instance.provideOPOkHttpClient(appContext));
    }
}
