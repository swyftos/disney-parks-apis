package com.disney.id.android.dependencyinjection;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideFEETOkHttpClientFactory implements Factory<OkHttpClient> {
    private final Provider<Context> appContextProvider;
    private final DIModule module;

    private DIModule_ProvideFEETOkHttpClientFactory(DIModule module, Provider<Context> appContextProvider) {
        this.module = module;
        this.appContextProvider = appContextProvider;
    }

    public OkHttpClient get() {
        return provideFEETOkHttpClient(this.module, (Context) this.appContextProvider.get());
    }

    public static DIModule_ProvideFEETOkHttpClientFactory create(DIModule module, Provider<Context> appContextProvider) {
        return new DIModule_ProvideFEETOkHttpClientFactory(module, appContextProvider);
    }

    public static OkHttpClient provideFEETOkHttpClient(DIModule instance, Context appContext) {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(instance.provideFEETOkHttpClient(appContext));
    }
}
