package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.disney.id.android.session.Session;
import javax.inject.Provider;
import jm0.e;
import jm0.i;
import jm0.j;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes32.dex */
public final class DIModule_ProvideOrchestrationGraphOkHttpClientFactory implements e<OkHttpClient> {
    private final j<Context> appContextProvider;
    private final DIModule module;
    private final j<Session> sessionProvider;

    private DIModule_ProvideOrchestrationGraphOkHttpClientFactory(DIModule dIModule, j<Context> jVar, j<Session> jVar2) {
        this.module = dIModule;
        this.appContextProvider = jVar;
        this.sessionProvider = jVar2;
    }

    public static DIModule_ProvideOrchestrationGraphOkHttpClientFactory create(DIModule dIModule, j<Context> jVar, j<Session> jVar2) {
        return new DIModule_ProvideOrchestrationGraphOkHttpClientFactory(dIModule, jVar, jVar2);
    }

    public static OkHttpClient provideOrchestrationGraphOkHttpClient(DIModule dIModule, Context context, Provider<Session> provider) {
        return (OkHttpClient) i.e(dIModule.provideOrchestrationGraphOkHttpClient(context, provider));
    }

    public OkHttpClient get() {
        return provideOrchestrationGraphOkHttpClient(this.module, (Context) this.appContextProvider.get(), this.sessionProvider);
    }
}
