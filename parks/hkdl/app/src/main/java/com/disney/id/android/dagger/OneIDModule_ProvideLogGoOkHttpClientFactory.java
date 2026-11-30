package com.disney.id.android.dagger;

import android.content.Context;
import dl0.e;
import dl0.i;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class OneIDModule_ProvideLogGoOkHttpClientFactory implements e<OkHttpClient> {
    private final Provider<Context> appContextProvider;
    private final OneIDModule module;

    public OneIDModule_ProvideLogGoOkHttpClientFactory(OneIDModule oneIDModule, Provider<Context> provider) {
        this.module = oneIDModule;
        this.appContextProvider = provider;
    }

    public static OneIDModule_ProvideLogGoOkHttpClientFactory create(OneIDModule oneIDModule, Provider<Context> provider) {
        return new OneIDModule_ProvideLogGoOkHttpClientFactory(oneIDModule, provider);
    }

    public static OkHttpClient provideLogGoOkHttpClient(OneIDModule oneIDModule, Context context) {
        return (OkHttpClient) i.e(oneIDModule.provideLogGoOkHttpClient(context));
    }

    public OkHttpClient get() {
        return provideLogGoOkHttpClient(this.module, (Context) this.appContextProvider.get());
    }
}
