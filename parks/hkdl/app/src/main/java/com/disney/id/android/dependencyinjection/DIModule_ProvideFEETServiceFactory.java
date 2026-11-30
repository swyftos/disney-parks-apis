package com.disney.id.android.dependencyinjection;

import com.disney.id.android.network.FEETService;
import com.google.gson.Gson;
import dl0.e;
import dl0.i;
import dl0.j;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideFEETServiceFactory implements e<FEETService> {
    private final j<Gson> gsonProvider;
    private final j<HttpUrl> httpUrlProvider;
    private final DIModule module;
    private final j<OkHttpClient> okHttpClientProvider;

    private DIModule_ProvideFEETServiceFactory(DIModule dIModule, j<OkHttpClient> jVar, j<HttpUrl> jVar2, j<Gson> jVar3) {
        this.module = dIModule;
        this.okHttpClientProvider = jVar;
        this.httpUrlProvider = jVar2;
        this.gsonProvider = jVar3;
    }

    public static DIModule_ProvideFEETServiceFactory create(DIModule dIModule, j<OkHttpClient> jVar, j<HttpUrl> jVar2, j<Gson> jVar3) {
        return new DIModule_ProvideFEETServiceFactory(dIModule, jVar, jVar2, jVar3);
    }

    public static FEETService provideFEETService(DIModule dIModule, OkHttpClient okHttpClient, HttpUrl httpUrl, Gson gson) {
        return (FEETService) i.e(dIModule.provideFEETService(okHttpClient, httpUrl, gson));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FEETService m178get() {
        return provideFEETService(this.module, (OkHttpClient) this.okHttpClientProvider.get(), (HttpUrl) this.httpUrlProvider.get(), (Gson) this.gsonProvider.get());
    }
}
