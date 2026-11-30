package com.disney.id.android.dependencyinjection;

import android.content.Context;
import dl0.e;
import dl0.i;
import dl0.j;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideDSLOkHttpClientFactory implements e<OkHttpClient> {
    private final j<Context> appContextProvider;
    private final DIModule module;

    private DIModule_ProvideDSLOkHttpClientFactory(DIModule dIModule, j<Context> jVar) {
        this.module = dIModule;
        this.appContextProvider = jVar;
    }

    public static DIModule_ProvideDSLOkHttpClientFactory create(DIModule dIModule, j<Context> jVar) {
        return new DIModule_ProvideDSLOkHttpClientFactory(dIModule, jVar);
    }

    public static OkHttpClient provideDSLOkHttpClient(DIModule dIModule, Context context) {
        return (OkHttpClient) i.e(dIModule.provideDSLOkHttpClient(context));
    }

    public OkHttpClient get() {
        return provideDSLOkHttpClient(this.module, (Context) this.appContextProvider.get());
    }
}
