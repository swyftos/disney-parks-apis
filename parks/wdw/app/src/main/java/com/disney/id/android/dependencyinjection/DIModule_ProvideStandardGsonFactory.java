package com.disney.id.android.dependencyinjection;

import com.google.gson.Gson;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes32.dex */
public final class DIModule_ProvideStandardGsonFactory implements e<Gson> {
    private final DIModule module;

    private DIModule_ProvideStandardGsonFactory(DIModule dIModule) {
        this.module = dIModule;
    }

    public static DIModule_ProvideStandardGsonFactory create(DIModule dIModule) {
        return new DIModule_ProvideStandardGsonFactory(dIModule);
    }

    public static Gson provideStandardGson(DIModule dIModule) {
        return (Gson) i.e(dIModule.provideStandardGson());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Gson m98get() {
        return provideStandardGson(this.module);
    }
}
