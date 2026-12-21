package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import android.content.Context;
import com.disney.wdpro.analytics.NewRelicCrashHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ManagementOptionsModule_ProvideNewRelicCrashHelper$dcl_magicband_plus_releaseFactory implements Factory<NewRelicCrashHelper> {
    private final Provider<Context> contextProvider;
    private final ManagementOptionsModule module;

    private ManagementOptionsModule_ProvideNewRelicCrashHelper$dcl_magicband_plus_releaseFactory(ManagementOptionsModule managementOptionsModule, Provider<Context> provider) {
        this.module = managementOptionsModule;
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NewRelicCrashHelper m989get() {
        return provideNewRelicCrashHelper$dcl_magicband_plus_release(this.module, (Context) this.contextProvider.get());
    }

    public static ManagementOptionsModule_ProvideNewRelicCrashHelper$dcl_magicband_plus_releaseFactory create(ManagementOptionsModule managementOptionsModule, Provider<Context> provider) {
        return new ManagementOptionsModule_ProvideNewRelicCrashHelper$dcl_magicband_plus_releaseFactory(managementOptionsModule, provider);
    }

    public static NewRelicCrashHelper provideNewRelicCrashHelper$dcl_magicband_plus_release(ManagementOptionsModule managementOptionsModule, Context context) {
        return (NewRelicCrashHelper) Preconditions.checkNotNullFromProvides(managementOptionsModule.provideNewRelicCrashHelper$dcl_magicband_plus_release(context));
    }
}
