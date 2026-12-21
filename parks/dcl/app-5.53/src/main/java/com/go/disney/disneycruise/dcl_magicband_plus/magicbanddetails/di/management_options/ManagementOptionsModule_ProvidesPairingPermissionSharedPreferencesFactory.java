package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.perission.PairingPermissionsPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ManagementOptionsModule_ProvidesPairingPermissionSharedPreferencesFactory implements Factory<PairingPermissionsPreferences> {
    private final ManagementOptionsModule module;
    private final Provider<SharedPreferences> prefsProvider;

    private ManagementOptionsModule_ProvidesPairingPermissionSharedPreferencesFactory(ManagementOptionsModule managementOptionsModule, Provider<SharedPreferences> provider) {
        this.module = managementOptionsModule;
        this.prefsProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PairingPermissionsPreferences m996get() {
        return providesPairingPermissionSharedPreferences(this.module, (SharedPreferences) this.prefsProvider.get());
    }

    public static ManagementOptionsModule_ProvidesPairingPermissionSharedPreferencesFactory create(ManagementOptionsModule managementOptionsModule, Provider<SharedPreferences> provider) {
        return new ManagementOptionsModule_ProvidesPairingPermissionSharedPreferencesFactory(managementOptionsModule, provider);
    }

    public static PairingPermissionsPreferences providesPairingPermissionSharedPreferences(ManagementOptionsModule managementOptionsModule, SharedPreferences sharedPreferences) {
        return (PairingPermissionsPreferences) Preconditions.checkNotNullFromProvides(managementOptionsModule.providesPairingPermissionSharedPreferences(sharedPreferences));
    }
}
