package com.go.disney.disneycruise.di;

import android.app.Application;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideApiHeaderProviderPreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Application> applicationProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideApiHeaderProviderPreferencesFactory(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        this.module = dclCommonsModule;
        this.applicationProvider = provider;
    }

    @Override // javax.inject.Provider
    public SharedPreferences get() {
        return provideApiHeaderProviderPreferences(this.module, this.applicationProvider.get());
    }

    public static DclCommonsModule_ProvideApiHeaderProviderPreferencesFactory create(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        return new DclCommonsModule_ProvideApiHeaderProviderPreferencesFactory(dclCommonsModule, provider);
    }

    public static SharedPreferences provideApiHeaderProviderPreferences(DclCommonsModule dclCommonsModule, Application application) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideApiHeaderProviderPreferences(application));
    }
}
