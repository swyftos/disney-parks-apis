package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import android.content.Context;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ManagementOptionsModule_ProvideMAContainerConfigFactoryFactory implements Factory<MAContainerConfig> {
    private final Provider<Context> contextProvider;
    private final ManagementOptionsModule module;

    private ManagementOptionsModule_ProvideMAContainerConfigFactoryFactory(ManagementOptionsModule managementOptionsModule, Provider<Context> provider) {
        this.module = managementOptionsModule;
        this.contextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAContainerConfig m988get() {
        return provideMAContainerConfigFactory(this.module, (Context) this.contextProvider.get());
    }

    public static ManagementOptionsModule_ProvideMAContainerConfigFactoryFactory create(ManagementOptionsModule managementOptionsModule, Provider<Context> provider) {
        return new ManagementOptionsModule_ProvideMAContainerConfigFactoryFactory(managementOptionsModule, provider);
    }

    public static MAContainerConfig provideMAContainerConfigFactory(ManagementOptionsModule managementOptionsModule, Context context) {
        return (MAContainerConfig) Preconditions.checkNotNullFromProvides(managementOptionsModule.provideMAContainerConfigFactory(context));
    }
}
