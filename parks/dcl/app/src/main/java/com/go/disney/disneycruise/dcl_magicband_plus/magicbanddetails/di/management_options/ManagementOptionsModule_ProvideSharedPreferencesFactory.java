package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ManagementOptionsModule_ProvideSharedPreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;
    private final ManagementOptionsModule module;

    private ManagementOptionsModule_ProvideSharedPreferencesFactory(ManagementOptionsModule managementOptionsModule, Provider<Context> provider) {
        this.module = managementOptionsModule;
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider
    public SharedPreferences get() {
        return provideSharedPreferences(this.module, this.contextProvider.get());
    }

    public static ManagementOptionsModule_ProvideSharedPreferencesFactory create(ManagementOptionsModule managementOptionsModule, Provider<Context> provider) {
        return new ManagementOptionsModule_ProvideSharedPreferencesFactory(managementOptionsModule, provider);
    }

    public static SharedPreferences provideSharedPreferences(ManagementOptionsModule managementOptionsModule, Context context) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(managementOptionsModule.provideSharedPreferences(context));
    }
}
