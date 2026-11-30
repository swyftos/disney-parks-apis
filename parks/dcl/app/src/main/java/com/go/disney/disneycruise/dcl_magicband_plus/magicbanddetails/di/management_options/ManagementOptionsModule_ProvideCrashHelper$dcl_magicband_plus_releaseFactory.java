package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import android.content.SharedPreferences;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.analytics.NewRelicCrashHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ManagementOptionsModule_ProvideCrashHelper$dcl_magicband_plus_releaseFactory implements Factory<CrashHelper> {
    private final ManagementOptionsModule module;
    private final Provider<NewRelicCrashHelper> newRelicCrashHelperProvider;
    private final Provider<SharedPreferences> sharedPrefsProvider;

    private ManagementOptionsModule_ProvideCrashHelper$dcl_magicband_plus_releaseFactory(ManagementOptionsModule managementOptionsModule, Provider<SharedPreferences> provider, Provider<NewRelicCrashHelper> provider2) {
        this.module = managementOptionsModule;
        this.sharedPrefsProvider = provider;
        this.newRelicCrashHelperProvider = provider2;
    }

    @Override // javax.inject.Provider
    public CrashHelper get() {
        return provideCrashHelper$dcl_magicband_plus_release(this.module, this.sharedPrefsProvider.get(), this.newRelicCrashHelperProvider.get());
    }

    public static ManagementOptionsModule_ProvideCrashHelper$dcl_magicband_plus_releaseFactory create(ManagementOptionsModule managementOptionsModule, Provider<SharedPreferences> provider, Provider<NewRelicCrashHelper> provider2) {
        return new ManagementOptionsModule_ProvideCrashHelper$dcl_magicband_plus_releaseFactory(managementOptionsModule, provider, provider2);
    }

    public static CrashHelper provideCrashHelper$dcl_magicband_plus_release(ManagementOptionsModule managementOptionsModule, SharedPreferences sharedPreferences, NewRelicCrashHelper newRelicCrashHelper) {
        return (CrashHelper) Preconditions.checkNotNullFromProvides(managementOptionsModule.provideCrashHelper$dcl_magicband_plus_release(sharedPreferences, newRelicCrashHelper));
    }
}
