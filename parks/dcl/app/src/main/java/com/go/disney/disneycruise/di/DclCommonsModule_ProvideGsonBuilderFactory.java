package com.go.disney.disneycruise.di;

import com.google.gson.GsonBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideGsonBuilderFactory implements Factory<GsonBuilder> {
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideGsonBuilderFactory(DclCommonsModule dclCommonsModule) {
        this.module = dclCommonsModule;
    }

    @Override // javax.inject.Provider
    public GsonBuilder get() {
        return provideGsonBuilder(this.module);
    }

    public static DclCommonsModule_ProvideGsonBuilderFactory create(DclCommonsModule dclCommonsModule) {
        return new DclCommonsModule_ProvideGsonBuilderFactory(dclCommonsModule);
    }

    public static GsonBuilder provideGsonBuilder(DclCommonsModule dclCommonsModule) {
        return (GsonBuilder) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideGsonBuilder());
    }
}
