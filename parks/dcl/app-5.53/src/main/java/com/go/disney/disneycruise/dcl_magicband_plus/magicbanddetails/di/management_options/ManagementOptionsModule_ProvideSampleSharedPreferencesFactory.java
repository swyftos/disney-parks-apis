package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ManagementOptionsModule_ProvideSampleSharedPreferencesFactory implements Factory<SharedPreferences> {
    private final ManagementOptionsModule module;
    private final Provider<SharedPreferences> preferencesProvider;

    private ManagementOptionsModule_ProvideSampleSharedPreferencesFactory(ManagementOptionsModule managementOptionsModule, Provider<SharedPreferences> provider) {
        this.module = managementOptionsModule;
        this.preferencesProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SharedPreferences m992get() {
        return provideSampleSharedPreferences(this.module, (SharedPreferences) this.preferencesProvider.get());
    }

    public static ManagementOptionsModule_ProvideSampleSharedPreferencesFactory create(ManagementOptionsModule managementOptionsModule, Provider<SharedPreferences> provider) {
        return new ManagementOptionsModule_ProvideSampleSharedPreferencesFactory(managementOptionsModule, provider);
    }

    public static SharedPreferences provideSampleSharedPreferences(ManagementOptionsModule managementOptionsModule, SharedPreferences sharedPreferences) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(managementOptionsModule.provideSampleSharedPreferences(sharedPreferences));
    }
}
