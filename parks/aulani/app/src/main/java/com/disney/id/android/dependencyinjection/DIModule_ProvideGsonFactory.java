package com.disney.id.android.dependencyinjection;

import com.google.gson.Gson;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideGsonFactory implements Factory<Gson> {
    private final DIModule module;

    private DIModule_ProvideGsonFactory(DIModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Gson m350get() {
        return provideGson(this.module);
    }

    public static DIModule_ProvideGsonFactory create(DIModule module) {
        return new DIModule_ProvideGsonFactory(module);
    }

    public static Gson provideGson(DIModule instance) {
        return (Gson) Preconditions.checkNotNullFromProvides(instance.provideGson());
    }
}
