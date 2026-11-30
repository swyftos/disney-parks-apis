package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.utilities.ServerTimeHolder;
import com.disney.id.android.network.OrchestrationGraphService;
import com.google.gson.Gson;
import okhttp3.OkHttpClient;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DIModule_ProvideOrchestrationGraphServiceFactory implements e<OrchestrationGraphService> {
    private final j<String> baseUrlProvider;
    private final j<Gson> gsonProvider;
    private final DIModule module;
    private final j<OkHttpClient> okHttpClientProvider;
    private final j<ServerTimeHolder> serverTimeHolderProvider;

    private DIModule_ProvideOrchestrationGraphServiceFactory(DIModule dIModule, j<OkHttpClient> jVar, j<String> jVar2, j<Gson> jVar3, j<ServerTimeHolder> jVar4) {
        this.module = dIModule;
        this.okHttpClientProvider = jVar;
        this.baseUrlProvider = jVar2;
        this.gsonProvider = jVar3;
        this.serverTimeHolderProvider = jVar4;
    }

    public static DIModule_ProvideOrchestrationGraphServiceFactory create(DIModule dIModule, j<OkHttpClient> jVar, j<String> jVar2, j<Gson> jVar3, j<ServerTimeHolder> jVar4) {
        return new DIModule_ProvideOrchestrationGraphServiceFactory(dIModule, jVar, jVar2, jVar3, jVar4);
    }

    public static OrchestrationGraphService provideOrchestrationGraphService(DIModule dIModule, OkHttpClient okHttpClient, String str, Gson gson, ServerTimeHolder serverTimeHolder) {
        return (OrchestrationGraphService) i.e(dIModule.provideOrchestrationGraphService(okHttpClient, str, gson, serverTimeHolder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrchestrationGraphService m83get() {
        return provideOrchestrationGraphService(this.module, (OkHttpClient) this.okHttpClientProvider.get(), (String) this.baseUrlProvider.get(), (Gson) this.gsonProvider.get(), (ServerTimeHolder) this.serverTimeHolderProvider.get());
    }
}
