package com.disney.id.android.dependencyinjection;

import com.disney.id.android.network.OrchestrationGraphService;
import com.google.gson.Gson;
import dl0.e;
import dl0.i;
import dl0.j;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideOrchestrationGraphServiceFactory implements e<OrchestrationGraphService> {
    private final j<String> baseUrlProvider;
    private final j<Gson> gsonProvider;
    private final DIModule module;
    private final j<OkHttpClient> okHttpClientProvider;

    private DIModule_ProvideOrchestrationGraphServiceFactory(DIModule dIModule, j<OkHttpClient> jVar, j<String> jVar2, j<Gson> jVar3) {
        this.module = dIModule;
        this.okHttpClientProvider = jVar;
        this.baseUrlProvider = jVar2;
        this.gsonProvider = jVar3;
    }

    public static DIModule_ProvideOrchestrationGraphServiceFactory create(DIModule dIModule, j<OkHttpClient> jVar, j<String> jVar2, j<Gson> jVar3) {
        return new DIModule_ProvideOrchestrationGraphServiceFactory(dIModule, jVar, jVar2, jVar3);
    }

    public static OrchestrationGraphService provideOrchestrationGraphService(DIModule dIModule, OkHttpClient okHttpClient, String str, Gson gson) {
        return (OrchestrationGraphService) i.e(dIModule.provideOrchestrationGraphService(okHttpClient, str, gson));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrchestrationGraphService m189get() {
        return provideOrchestrationGraphService(this.module, (OkHttpClient) this.okHttpClientProvider.get(), (String) this.baseUrlProvider.get(), (Gson) this.gsonProvider.get());
    }
}
