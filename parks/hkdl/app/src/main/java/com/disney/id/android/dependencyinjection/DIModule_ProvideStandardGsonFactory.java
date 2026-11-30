package com.disney.id.android.dependencyinjection;

import com.google.gson.Gson;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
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
    public Gson m203get() {
        return provideStandardGson(this.module);
    }
}
