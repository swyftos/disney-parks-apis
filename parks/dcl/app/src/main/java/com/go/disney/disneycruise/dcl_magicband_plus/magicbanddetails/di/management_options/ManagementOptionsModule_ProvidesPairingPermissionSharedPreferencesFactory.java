package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.perission.PairingPermissionsPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ManagementOptionsModule_ProvidesPairingPermissionSharedPreferencesFactory implements Factory<PairingPermissionsPreferences> {
    private final ManagementOptionsModule module;
    private final Provider<SharedPreferences> prefsProvider;

    private ManagementOptionsModule_ProvidesPairingPermissionSharedPreferencesFactory(ManagementOptionsModule managementOptionsModule, Provider<SharedPreferences> provider) {
        this.module = managementOptionsModule;
        this.prefsProvider = provider;
    }

    @Override // javax.inject.Provider
    public PairingPermissionsPreferences get() {
        return providesPairingPermissionSharedPreferences(this.module, this.prefsProvider.get());
    }

    public static ManagementOptionsModule_ProvidesPairingPermissionSharedPreferencesFactory create(ManagementOptionsModule managementOptionsModule, Provider<SharedPreferences> provider) {
        return new ManagementOptionsModule_ProvidesPairingPermissionSharedPreferencesFactory(managementOptionsModule, provider);
    }

    public static PairingPermissionsPreferences providesPairingPermissionSharedPreferences(ManagementOptionsModule managementOptionsModule, SharedPreferences sharedPreferences) {
        return (PairingPermissionsPreferences) Preconditions.checkNotNullFromProvides(managementOptionsModule.providesPairingPermissionSharedPreferences(sharedPreferences));
    }
}
