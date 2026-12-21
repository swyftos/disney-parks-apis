package com.go.disney.disneycruise.di;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideGsonFactory implements Factory<Gson> {
    private final Provider<GsonBuilder> builderProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideGsonFactory(DclCommonsModule dclCommonsModule, Provider<GsonBuilder> provider) {
        this.module = dclCommonsModule;
        this.builderProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Gson m1074get() {
        return provideGson(this.module, (GsonBuilder) this.builderProvider.get());
    }

    public static DclCommonsModule_ProvideGsonFactory create(DclCommonsModule dclCommonsModule, Provider<GsonBuilder> provider) {
        return new DclCommonsModule_ProvideGsonFactory(dclCommonsModule, provider);
    }

    public static Gson provideGson(DclCommonsModule dclCommonsModule, GsonBuilder gsonBuilder) {
        return (Gson) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideGson(gsonBuilder));
    }
}
