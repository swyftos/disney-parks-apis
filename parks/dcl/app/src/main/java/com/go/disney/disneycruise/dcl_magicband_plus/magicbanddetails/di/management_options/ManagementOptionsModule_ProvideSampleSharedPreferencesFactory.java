package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ManagementOptionsModule_ProvideSampleSharedPreferencesFactory implements Factory<SharedPreferences> {
    private final ManagementOptionsModule module;
    private final Provider<SharedPreferences> preferencesProvider;

    private ManagementOptionsModule_ProvideSampleSharedPreferencesFactory(ManagementOptionsModule managementOptionsModule, Provider<SharedPreferences> provider) {
        this.module = managementOptionsModule;
        this.preferencesProvider = provider;
    }

    @Override // javax.inject.Provider
    public SharedPreferences get() {
        return provideSampleSharedPreferences(this.module, this.preferencesProvider.get());
    }

    public static ManagementOptionsModule_ProvideSampleSharedPreferencesFactory create(ManagementOptionsModule managementOptionsModule, Provider<SharedPreferences> provider) {
        return new ManagementOptionsModule_ProvideSampleSharedPreferencesFactory(managementOptionsModule, provider);
    }

    public static SharedPreferences provideSampleSharedPreferences(ManagementOptionsModule managementOptionsModule, SharedPreferences sharedPreferences) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(managementOptionsModule.provideSampleSharedPreferences(sharedPreferences));
    }
}
