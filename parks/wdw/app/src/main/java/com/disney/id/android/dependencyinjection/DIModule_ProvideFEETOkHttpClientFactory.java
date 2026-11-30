package com.disney.id.android.dependencyinjection;

import android.content.Context;
import jm0.e;
import jm0.i;
import jm0.j;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes32.dex */
public final class DIModule_ProvideFEETOkHttpClientFactory implements e<OkHttpClient> {
    private final j<Context> appContextProvider;
    private final DIModule module;

    private DIModule_ProvideFEETOkHttpClientFactory(DIModule dIModule, j<Context> jVar) {
        this.module = dIModule;
        this.appContextProvider = jVar;
    }

    public static DIModule_ProvideFEETOkHttpClientFactory create(DIModule dIModule, j<Context> jVar) {
        return new DIModule_ProvideFEETOkHttpClientFactory(dIModule, jVar);
    }

    public static OkHttpClient provideFEETOkHttpClient(DIModule dIModule, Context context) {
        return (OkHttpClient) i.e(dIModule.provideFEETOkHttpClient(context));
    }

    public OkHttpClient get() {
        return provideFEETOkHttpClient(this.module, (Context) this.appContextProvider.get());
    }
}
