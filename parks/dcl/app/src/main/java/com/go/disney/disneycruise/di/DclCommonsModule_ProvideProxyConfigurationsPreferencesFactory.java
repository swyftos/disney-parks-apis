package com.go.disney.disneycruise.di;

import android.app.Application;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideProxyConfigurationsPreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Application> applicationProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideProxyConfigurationsPreferencesFactory(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        this.module = dclCommonsModule;
        this.applicationProvider = provider;
    }

    @Override // javax.inject.Provider
    public SharedPreferences get() {
        return provideProxyConfigurationsPreferences(this.module, this.applicationProvider.get());
    }

    public static DclCommonsModule_ProvideProxyConfigurationsPreferencesFactory create(DclCommonsModule dclCommonsModule, Provider<Application> provider) {
        return new DclCommonsModule_ProvideProxyConfigurationsPreferencesFactory(dclCommonsModule, provider);
    }

    public static SharedPreferences provideProxyConfigurationsPreferences(DclCommonsModule dclCommonsModule, Application application) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideProxyConfigurationsPreferences(application));
    }
}
