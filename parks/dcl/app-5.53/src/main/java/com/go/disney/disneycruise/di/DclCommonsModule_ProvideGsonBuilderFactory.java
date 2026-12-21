package com.go.disney.disneycruise.di;

import com.google.gson.GsonBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideGsonBuilderFactory implements Factory<GsonBuilder> {
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideGsonBuilderFactory(DclCommonsModule dclCommonsModule) {
        this.module = dclCommonsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GsonBuilder m1072get() {
        return provideGsonBuilder(this.module);
    }

    public static DclCommonsModule_ProvideGsonBuilderFactory create(DclCommonsModule dclCommonsModule) {
        return new DclCommonsModule_ProvideGsonBuilderFactory(dclCommonsModule);
    }

    public static GsonBuilder provideGsonBuilder(DclCommonsModule dclCommonsModule) {
        return (GsonBuilder) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideGsonBuilder());
    }
}
