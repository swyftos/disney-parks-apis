package com.disney.id.android.dependencyinjection;

import com.google.gson.Gson;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DIModule_ProvideGsonFactory implements e<Gson> {
    private final DIModule module;

    private DIModule_ProvideGsonFactory(DIModule dIModule) {
        this.module = dIModule;
    }

    public static DIModule_ProvideGsonFactory create(DIModule dIModule) {
        return new DIModule_ProvideGsonFactory(dIModule);
    }

    public static Gson provideGson(DIModule dIModule) {
        return (Gson) i.e(dIModule.provideGson());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Gson m74get() {
        return provideGson(this.module);
    }
}
