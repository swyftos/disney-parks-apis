package com.disney.id.android.dagger;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class OneIDModule_ProvideLogGoOkHttpClientFactory implements Factory<OkHttpClient> {
    private final Provider<Context> appContextProvider;
    private final OneIDModule module;

    public OneIDModule_ProvideLogGoOkHttpClientFactory(OneIDModule oneIDModule, Provider<Context> provider) {
        this.module = oneIDModule;
        this.appContextProvider = provider;
    }

    @Override // javax.inject.Provider
    public OkHttpClient get() {
        return provideLogGoOkHttpClient(this.module, this.appContextProvider.get());
    }

    public static OneIDModule_ProvideLogGoOkHttpClientFactory create(OneIDModule oneIDModule, Provider<Context> provider) {
        return new OneIDModule_ProvideLogGoOkHttpClientFactory(oneIDModule, provider);
    }

    public static OkHttpClient provideLogGoOkHttpClient(OneIDModule oneIDModule, Context context) {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(oneIDModule.provideLogGoOkHttpClient(context));
    }
}
