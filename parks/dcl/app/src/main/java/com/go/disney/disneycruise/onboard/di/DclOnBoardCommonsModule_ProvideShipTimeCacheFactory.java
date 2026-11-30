package com.go.disney.disneycruise.onboard.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideShipTimeCacheFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideShipTimeCacheFactory(DclOnBoardCommonsModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public SharedPreferences get() {
        return provideShipTimeCache(this.module, this.contextProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideShipTimeCacheFactory create(DclOnBoardCommonsModule module, Provider<Context> contextProvider) {
        return new DclOnBoardCommonsModule_ProvideShipTimeCacheFactory(module, contextProvider);
    }

    public static SharedPreferences provideShipTimeCache(DclOnBoardCommonsModule instance, Context context) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(instance.provideShipTimeCache(context));
    }
}
