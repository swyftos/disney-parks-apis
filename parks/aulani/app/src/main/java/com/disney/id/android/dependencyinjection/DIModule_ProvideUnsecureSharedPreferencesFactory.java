package com.disney.id.android.dependencyinjection;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideUnsecureSharedPreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Context> appContextProvider;
    private final DIModule module;

    private DIModule_ProvideUnsecureSharedPreferencesFactory(DIModule module, Provider<Context> appContextProvider) {
        this.module = module;
        this.appContextProvider = appContextProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SharedPreferences m378get() {
        return provideUnsecureSharedPreferences(this.module, (Context) this.appContextProvider.get());
    }

    public static DIModule_ProvideUnsecureSharedPreferencesFactory create(DIModule module, Provider<Context> appContextProvider) {
        return new DIModule_ProvideUnsecureSharedPreferencesFactory(module, appContextProvider);
    }

    public static SharedPreferences provideUnsecureSharedPreferences(DIModule instance, Context appContext) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(instance.provideUnsecureSharedPreferences(appContext));
    }
}
