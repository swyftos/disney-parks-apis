package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.disney.id.android.session.Session;
import javax.inject.Provider;
import okhttp3.OkHttpClient;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DIModule_ProvideIdPOkHttpClientFactory implements e<OkHttpClient> {
    private final j<Context> appContextProvider;
    private final DIModule module;
    private final j<Session> sessionProvider;

    private DIModule_ProvideIdPOkHttpClientFactory(DIModule dIModule, j<Context> jVar, j<Session> jVar2) {
        this.module = dIModule;
        this.appContextProvider = jVar;
        this.sessionProvider = jVar2;
    }

    public static DIModule_ProvideIdPOkHttpClientFactory create(DIModule dIModule, j<Context> jVar, j<Session> jVar2) {
        return new DIModule_ProvideIdPOkHttpClientFactory(dIModule, jVar, jVar2);
    }

    public static OkHttpClient provideIdPOkHttpClient(DIModule dIModule, Context context, Provider<Session> provider) {
        return (OkHttpClient) i.e(dIModule.provideIdPOkHttpClient(context, provider));
    }

    public OkHttpClient get() {
        return provideIdPOkHttpClient(this.module, (Context) this.appContextProvider.get(), this.sessionProvider);
    }
}
