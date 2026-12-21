package com.go.disney.disneycruise.di;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideOneTrustContextStoragePreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideOneTrustContextStoragePreferencesFactory(DclCommonsModule dclCommonsModule, Provider<Context> provider) {
        this.module = dclCommonsModule;
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SharedPreferences m1083get() {
        return provideOneTrustContextStoragePreferences(this.module, (Context) this.contextProvider.get());
    }

    public static DclCommonsModule_ProvideOneTrustContextStoragePreferencesFactory create(DclCommonsModule dclCommonsModule, Provider<Context> provider) {
        return new DclCommonsModule_ProvideOneTrustContextStoragePreferencesFactory(dclCommonsModule, provider);
    }

    public static SharedPreferences provideOneTrustContextStoragePreferences(DclCommonsModule dclCommonsModule, Context context) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideOneTrustContextStoragePreferences(context));
    }
}
