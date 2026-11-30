package com.disney.id.android.dependencyinjection;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideMigrationOkHttpClientFactory implements Factory<OkHttpClient> {
    private final Provider<Context> appContextProvider;
    private final DIModule module;

    private DIModule_ProvideMigrationOkHttpClientFactory(DIModule module, Provider<Context> appContextProvider) {
        this.module = module;
        this.appContextProvider = appContextProvider;
    }

    public OkHttpClient get() {
        return provideMigrationOkHttpClient(this.module, (Context) this.appContextProvider.get());
    }

    public static DIModule_ProvideMigrationOkHttpClientFactory create(DIModule module, Provider<Context> appContextProvider) {
        return new DIModule_ProvideMigrationOkHttpClientFactory(module, appContextProvider);
    }

    public static OkHttpClient provideMigrationOkHttpClient(DIModule instance, Context appContext) {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(instance.provideMigrationOkHttpClient(appContext));
    }
}
