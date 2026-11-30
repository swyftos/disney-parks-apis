package com.go.disney.disneycruise.onboard.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideFavoritePreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideFavoritePreferencesFactory(DclOnBoardCommonsModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public SharedPreferences get() {
        return provideFavoritePreferences(this.module, this.contextProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideFavoritePreferencesFactory create(DclOnBoardCommonsModule module, Provider<Context> contextProvider) {
        return new DclOnBoardCommonsModule_ProvideFavoritePreferencesFactory(module, contextProvider);
    }

    public static SharedPreferences provideFavoritePreferences(DclOnBoardCommonsModule instance, Context context) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(instance.provideFavoritePreferences(context));
    }
}
