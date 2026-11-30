package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import android.content.Context;
import com.disney.wdpro.analytics.NewRelicCrashHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ManagementOptionsModule_ProvideNewRelicCrashHelper$dcl_magicband_plus_releaseFactory implements Factory<NewRelicCrashHelper> {
    private final Provider<Context> contextProvider;
    private final ManagementOptionsModule module;

    private ManagementOptionsModule_ProvideNewRelicCrashHelper$dcl_magicband_plus_releaseFactory(ManagementOptionsModule managementOptionsModule, Provider<Context> provider) {
        this.module = managementOptionsModule;
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider
    public NewRelicCrashHelper get() {
        return provideNewRelicCrashHelper$dcl_magicband_plus_release(this.module, this.contextProvider.get());
    }

    public static ManagementOptionsModule_ProvideNewRelicCrashHelper$dcl_magicband_plus_releaseFactory create(ManagementOptionsModule managementOptionsModule, Provider<Context> provider) {
        return new ManagementOptionsModule_ProvideNewRelicCrashHelper$dcl_magicband_plus_releaseFactory(managementOptionsModule, provider);
    }

    public static NewRelicCrashHelper provideNewRelicCrashHelper$dcl_magicband_plus_release(ManagementOptionsModule managementOptionsModule, Context context) {
        return (NewRelicCrashHelper) Preconditions.checkNotNullFromProvides(managementOptionsModule.provideNewRelicCrashHelper$dcl_magicband_plus_release(context));
    }
}
