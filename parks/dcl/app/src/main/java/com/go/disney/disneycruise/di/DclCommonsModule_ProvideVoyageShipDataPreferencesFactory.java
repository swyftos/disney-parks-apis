package com.go.disney.disneycruise.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideVoyageShipDataPreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideVoyageShipDataPreferencesFactory(DclCommonsModule dclCommonsModule, Provider<Context> provider) {
        this.module = dclCommonsModule;
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider
    public SharedPreferences get() {
        return provideVoyageShipDataPreferences(this.module, this.contextProvider.get());
    }

    public static DclCommonsModule_ProvideVoyageShipDataPreferencesFactory create(DclCommonsModule dclCommonsModule, Provider<Context> provider) {
        return new DclCommonsModule_ProvideVoyageShipDataPreferencesFactory(dclCommonsModule, provider);
    }

    public static SharedPreferences provideVoyageShipDataPreferences(DclCommonsModule dclCommonsModule, Context context) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideVoyageShipDataPreferences(context));
    }
}
