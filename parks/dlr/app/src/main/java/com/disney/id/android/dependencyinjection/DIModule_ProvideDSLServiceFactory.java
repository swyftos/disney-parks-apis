package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.utilities.ServerTimeHolder;
import com.disney.id.android.network.DSLService;
import com.google.gson.Gson;
import okhttp3.OkHttpClient;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DIModule_ProvideDSLServiceFactory implements e<DSLService> {
    private final j<String> baseUrlProvider;
    private final j<Gson> gsonProvider;
    private final DIModule module;
    private final j<OkHttpClient> okHttpClientProvider;
    private final j<ServerTimeHolder> serverTimeHolderProvider;

    private DIModule_ProvideDSLServiceFactory(DIModule dIModule, j<OkHttpClient> jVar, j<String> jVar2, j<Gson> jVar3, j<ServerTimeHolder> jVar4) {
        this.module = dIModule;
        this.okHttpClientProvider = jVar;
        this.baseUrlProvider = jVar2;
        this.gsonProvider = jVar3;
        this.serverTimeHolderProvider = jVar4;
    }

    public static DIModule_ProvideDSLServiceFactory create(DIModule dIModule, j<OkHttpClient> jVar, j<String> jVar2, j<Gson> jVar3, j<ServerTimeHolder> jVar4) {
        return new DIModule_ProvideDSLServiceFactory(dIModule, jVar, jVar2, jVar3, jVar4);
    }

    public static DSLService provideDSLService(DIModule dIModule, OkHttpClient okHttpClient, String str, Gson gson, ServerTimeHolder serverTimeHolder) {
        return (DSLService) i.e(dIModule.provideDSLService(okHttpClient, str, gson, serverTimeHolder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DSLService m66get() {
        return provideDSLService(this.module, (OkHttpClient) this.okHttpClientProvider.get(), (String) this.baseUrlProvider.get(), (Gson) this.gsonProvider.get(), (ServerTimeHolder) this.serverTimeHolderProvider.get());
    }
}
